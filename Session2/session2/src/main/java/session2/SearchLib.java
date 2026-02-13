package session2;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class SearchLib {
    public static Optional<Band> searchBuiltInBinary(List<Band> bandList, String bandName) {
        int i = Collections.binarySearch(bandList, new Band(bandName, 0F), App.nameComparator);
        if (i >= 0 && i < bandList.size()) {
            Band at = bandList.get(i);
            if (at.name().equalsIgnoreCase(bandName)) {
                return Optional.of(at);
            }
        }
        return Optional.empty();
    }

    public static Optional<Band> searchBuiltInBinary(List<Band> bandList, Float time) {
        int i = Collections.binarySearch(bandList, new Band("", time), App.timeComparator);
        if (i >= 0 && i < bandList.size()) {
            Band at = bandList.get(i);
            return Optional.of(at);
        }
        return Optional.empty();
    }

    public static Optional<Band> searchFilteredParallel(List<Band> bandList, Predicate<Band> predicate) {
        return bandList.parallelStream()
                .filter(predicate)
                .findAny();
    }

    public static Optional<Band> searchFilteredSerial(List<Band> bandList, Predicate<Band> predicate) {
        return bandList.stream()
                .filter(predicate)
                .findAny();
    }

    public static Optional<Band> searchLinear(List<Band> bandList, Predicate<Band> predicate) {
        for (Band band : bandList) {
            if (predicate.test(band)) {
                return Optional.of(band);
            }
        }
        return Optional.empty();
    }
}
