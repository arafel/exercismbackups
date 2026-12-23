extern crate unicode_segmentation;
use unicode_segmentation::UnicodeSegmentation;

pub fn naive_reverse(input: &str) -> String {
    let mut s = String::with_capacity(input.len());
    for c in input.chars().rev() {
        s.push(c);
    }
    s.to_string()
}

pub fn reverse(input: &str) -> String {
    let y: String = input.graphemes(true).rev().collect();
    y
}
