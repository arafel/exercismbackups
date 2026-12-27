(require 'clojure.math)

(ns darts)

(defn square
  [n]
  (* n n))

(defn score
  "Calculates the score of a dart throw."
  [x y]
  ;; function body
  (let [r (clojure.math/sqrt (+ (square x) (square y)))]
    (cond
      (<= r 1) 10
      (<= r 5) 5
      (<= r 10) 1
      :else 0)))
