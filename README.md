# THM

Porject validates a thesis about [HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html) operaitions complexity:
* k <=1: O(**1**)
* 1 < k <= 7: O(**n**)
* 7 < k: O(**log n**)

where k is number of entries under the same key hash (causing collision)
