// When It Is Impossible
// A hamster stays hungry when a bucket fits on neither side of it: each side is another hamster or the edge of the string.

// A hamster wall.
// An edge is as useless as a hamster, so put an H on both sides. Now every hungry case is the same picture, three hamsters in a row.

// "H"       →  "HHH"        alone
// "HH.."    →  "HHH..H"     two at the edge
// ".HHH."   →  "H.HHH.H"    three inside
// How Many Buckets
// One bucket per hamster, minus the shared ones.
// Every hamster now has an empty cell next to it, so one bucket each is always enough. A bucket feeds two hamsters only when it stands between them: each H.H saves one bucket.

// Which pairs share?
// In a chain like H.H.H the middle hamster can't save a bucket twice. Pair them from the left: the first with the second, and the third gets its own. That is what count does: it takes matches from the left without overlaps.

// H.H.H     3 hamsters - 1 pair = 2 buckets     HBH.H → HBHBH
// H.H.H.H   4 hamsters - 2 pairs = 2 buckets    HBH.HBH



class Solution {
    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH"))
            return -1;
        int n = hamsters.length();
        int count = n - hamsters.replace("H", "").length();
        int pairs = (n - hamsters.replace("H.H", "").length()) / 3;
        return count - pairs;
    }
}
