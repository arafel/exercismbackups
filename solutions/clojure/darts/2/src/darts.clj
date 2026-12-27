(require 'clojure.math)

(ns darts)

(defn score
  "Calculates the score of a dart throw."
  [x y]
  (let [r (clojure.math/hypot x y)]
    (cond
      (<= r 1) 10
      (<= r 5) 5
      (<= r 10) 1
      :else 0)))
