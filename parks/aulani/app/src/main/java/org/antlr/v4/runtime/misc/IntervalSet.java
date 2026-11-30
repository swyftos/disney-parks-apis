package org.antlr.v4.runtime.misc;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.antlr.v4.runtime.Lexer;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class IntervalSet implements IntSet {
    public static final IntervalSet COMPLETE_CHAR_SET = of(0, Lexer.MAX_CHAR_VALUE);
    public static final IntervalSet EMPTY_SET = new IntervalSet(new int[0]);
    protected List<Interval> intervals;
    protected boolean readonly;

    public IntervalSet(List<Interval> list) {
        this.intervals = list;
    }

    public IntervalSet(IntervalSet intervalSet) {
        this(new int[0]);
        addAll((IntSet) intervalSet);
    }

    public IntervalSet(int... iArr) {
        if (iArr == null) {
            this.intervals = new ArrayList(2);
            return;
        }
        this.intervals = new ArrayList(iArr.length);
        for (int i : iArr) {
            add(i);
        }
    }

    public static IntervalSet of(int i) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        intervalSet.add(i);
        return intervalSet;
    }

    public static IntervalSet of(int i, int i2) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        intervalSet.add(i, i2);
        return intervalSet;
    }

    public void clear() {
        if (this.readonly) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        this.intervals.clear();
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public void add(int i) {
        if (this.readonly) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        add(i, i);
    }

    public void add(int i, int i2) {
        add(Interval.of(i, i2));
    }

    protected void add(Interval interval) {
        if (this.readonly) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        if (interval.b < interval.a) {
            return;
        }
        ListIterator<Interval> listIterator = this.intervals.listIterator();
        while (listIterator.hasNext()) {
            Interval next = listIterator.next();
            if (interval.equals(next)) {
                return;
            }
            if (interval.adjacent(next) || !interval.disjoint(next)) {
                Interval intervalUnion = interval.union(next);
                listIterator.set(intervalUnion);
                while (listIterator.hasNext()) {
                    Interval next2 = listIterator.next();
                    if (!intervalUnion.adjacent(next2) && intervalUnion.disjoint(next2)) {
                        return;
                    }
                    listIterator.remove();
                    listIterator.previous();
                    listIterator.set(intervalUnion.union(next2));
                    listIterator.next();
                }
                return;
            }
            if (interval.startsBeforeDisjoint(next)) {
                listIterator.previous();
                listIterator.add(interval);
                return;
            }
        }
        this.intervals.add(interval);
    }

    public static IntervalSet or(IntervalSet[] intervalSetArr) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        for (IntervalSet intervalSet2 : intervalSetArr) {
            intervalSet.addAll((IntSet) intervalSet2);
        }
        return intervalSet;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public IntervalSet addAll(IntSet intSet) {
        if (intSet != null) {
            if (!(intSet instanceof IntervalSet)) {
                throw new IllegalArgumentException("can't add non IntSet (" + intSet.getClass().getName() + ") to IntervalSet");
            }
            IntervalSet intervalSet = (IntervalSet) intSet;
            int size = intervalSet.intervals.size();
            for (int i = 0; i < size; i++) {
                Interval interval = intervalSet.intervals.get(i);
                add(interval.a, interval.b);
            }
        }
        return this;
    }

    public IntervalSet complement(int i, int i2) {
        return complement((IntSet) of(i, i2));
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public IntervalSet complement(IntSet intSet) {
        if (intSet == null) {
            return null;
        }
        if (!(intSet instanceof IntervalSet)) {
            throw new IllegalArgumentException("can't complement with non IntervalSet (" + intSet.getClass().getName() + ")");
        }
        IntervalSet intervalSet = (IntervalSet) intSet;
        int maxElement = intervalSet.getMaxElement();
        IntervalSet intervalSet2 = new IntervalSet(new int[0]);
        int size = this.intervals.size();
        if (size != 0) {
            Interval interval = this.intervals.get(0);
            if (interval.a > 0) {
                intervalSet2.addAll((IntSet) of(0, interval.a - 1).and((IntSet) intervalSet));
            }
            for (int i = 1; i < size; i++) {
                intervalSet2.addAll((IntSet) of(this.intervals.get(i - 1).b + 1, this.intervals.get(i).a - 1).and((IntSet) intervalSet));
            }
            Interval interval2 = this.intervals.get(size - 1);
            if (interval2.b < maxElement) {
                intervalSet2.addAll((IntSet) of(interval2.b + 1, maxElement).and((IntSet) intervalSet));
            }
        }
        return intervalSet2;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public IntervalSet subtract(IntSet intSet) {
        return and((IntSet) ((IntervalSet) intSet).complement((IntSet) COMPLETE_CHAR_SET));
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public IntervalSet or(IntSet intSet) {
        IntervalSet intervalSet = new IntervalSet(new int[0]);
        intervalSet.addAll((IntSet) this);
        intervalSet.addAll(intSet);
        return intervalSet;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public IntervalSet and(IntSet intSet) {
        IntervalSet intervalSet = null;
        if (intSet == null) {
            return null;
        }
        List<Interval> list = this.intervals;
        List<Interval> list2 = ((IntervalSet) intSet).intervals;
        int size = list.size();
        int size2 = list2.size();
        int i = 0;
        int i2 = 0;
        while (i < size && i2 < size2) {
            Interval interval = list.get(i);
            Interval interval2 = list2.get(i2);
            if (!interval.startsBeforeDisjoint(interval2)) {
                if (!interval2.startsBeforeDisjoint(interval)) {
                    if (interval.properlyContains(interval2)) {
                        if (intervalSet == null) {
                            intervalSet = new IntervalSet(new int[0]);
                        }
                        intervalSet.add(interval.intersection(interval2));
                    } else if (interval2.properlyContains(interval)) {
                        if (intervalSet == null) {
                            intervalSet = new IntervalSet(new int[0]);
                        }
                        intervalSet.add(interval.intersection(interval2));
                    } else if (!interval.disjoint(interval2)) {
                        if (intervalSet == null) {
                            intervalSet = new IntervalSet(new int[0]);
                        }
                        intervalSet.add(interval.intersection(interval2));
                        if (!interval.startsAfterNonDisjoint(interval2)) {
                            if (interval2.startsAfterNonDisjoint(interval)) {
                            }
                        }
                    }
                }
                i2++;
            }
            i++;
        }
        return intervalSet == null ? new IntervalSet(new int[0]) : intervalSet;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public boolean contains(int i) {
        int size = this.intervals.size();
        for (int i2 = 0; i2 < size; i2++) {
            Interval interval = this.intervals.get(i2);
            int i3 = interval.a;
            int i4 = interval.b;
            if (i < i3) {
                break;
            }
            if (i >= i3 && i <= i4) {
                return true;
            }
        }
        return false;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public boolean isNil() {
        List<Interval> list = this.intervals;
        return list == null || list.isEmpty();
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public int getSingleElement() {
        List<Interval> list = this.intervals;
        if (list != null && list.size() == 1) {
            Interval interval = this.intervals.get(0);
            if (interval.a == interval.b) {
                return interval.a;
            }
        }
        return 0;
    }

    public int getMaxElement() {
        if (isNil()) {
            return 0;
        }
        List<Interval> list = this.intervals;
        return list.get(list.size() - 1).b;
    }

    public int getMinElement() {
        if (isNil()) {
            return 0;
        }
        int size = this.intervals.size();
        for (int i = 0; i < size; i++) {
            Interval interval = this.intervals.get(i);
            int i2 = interval.b;
            for (int i3 = interval.a; i3 <= i2; i3++) {
                if (i3 >= 0) {
                    return i3;
                }
            }
        }
        return 0;
    }

    public List<Interval> getIntervals() {
        return this.intervals;
    }

    public int hashCode() {
        int iInitialize = MurmurHash.initialize();
        for (Interval interval : this.intervals) {
            iInitialize = MurmurHash.update(MurmurHash.update(iInitialize, interval.a), interval.b);
        }
        return MurmurHash.finish(iInitialize, this.intervals.size() * 2);
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IntervalSet)) {
            return false;
        }
        return this.intervals.equals(((IntervalSet) obj).intervals);
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public String toString() {
        return toString(false);
    }

    public String toString(boolean z) {
        StringBuilder sb = new StringBuilder();
        List<Interval> list = this.intervals;
        if (list == null || list.isEmpty()) {
            return "{}";
        }
        if (size() > 1) {
            sb.append("{");
        }
        Iterator<Interval> it = this.intervals.iterator();
        while (it.hasNext()) {
            Interval next = it.next();
            int i = next.a;
            int i2 = next.b;
            if (i == i2) {
                if (i == -1) {
                    sb.append("<EOF>");
                } else if (z) {
                    sb.append("'").append((char) i).append("'");
                } else {
                    sb.append(i);
                }
            } else if (z) {
                sb.append("'").append((char) i).append("'..'").append((char) i2).append("'");
            } else {
                sb.append(i).append("..").append(i2);
            }
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        if (size() > 1) {
            sb.append("}");
        }
        return sb.toString();
    }

    public String toString(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        List<Interval> list = this.intervals;
        if (list == null || list.isEmpty()) {
            return "{}";
        }
        if (size() > 1) {
            sb.append("{");
        }
        Iterator<Interval> it = this.intervals.iterator();
        while (it.hasNext()) {
            Interval next = it.next();
            int i = next.a;
            int i2 = next.b;
            if (i == i2) {
                sb.append(elementName(strArr, i));
            } else {
                for (int i3 = i; i3 <= i2; i3++) {
                    if (i3 > i) {
                        sb.append(", ");
                    }
                    sb.append(elementName(strArr, i3));
                }
            }
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        if (size() > 1) {
            sb.append("}");
        }
        return sb.toString();
    }

    protected String elementName(String[] strArr, int i) {
        if (i == -1) {
            return "<EOF>";
        }
        if (i == -2) {
            return "<EPSILON>";
        }
        return strArr[i];
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public int size() {
        int size = this.intervals.size();
        if (size == 1) {
            Interval interval = this.intervals.get(0);
            return (interval.b - interval.a) + 1;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Interval interval2 = this.intervals.get(i2);
            i += (interval2.b - interval2.a) + 1;
        }
        return i;
    }

    public IntegerList toIntegerList() {
        IntegerList integerList = new IntegerList(size());
        int size = this.intervals.size();
        for (int i = 0; i < size; i++) {
            Interval interval = this.intervals.get(i);
            int i2 = interval.b;
            for (int i3 = interval.a; i3 <= i2; i3++) {
                integerList.add(i3);
            }
        }
        return integerList;
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public List<Integer> toList() {
        ArrayList arrayList = new ArrayList();
        int size = this.intervals.size();
        for (int i = 0; i < size; i++) {
            Interval interval = this.intervals.get(i);
            int i2 = interval.b;
            for (int i3 = interval.a; i3 <= i2; i3++) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        return arrayList;
    }

    public Set<Integer> toSet() {
        HashSet hashSet = new HashSet();
        for (Interval interval : this.intervals) {
            int i = interval.b;
            for (int i2 = interval.a; i2 <= i; i2++) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        return hashSet;
    }

    public int get(int i) {
        int size = this.intervals.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Interval interval = this.intervals.get(i3);
            int i4 = interval.b;
            for (int i5 = interval.a; i5 <= i4; i5++) {
                if (i2 == i) {
                    return i5;
                }
                i2++;
            }
        }
        return -1;
    }

    public int[] toArray() {
        return toIntegerList().toArray();
    }

    @Override // org.antlr.v4.runtime.misc.IntSet
    public void remove(int i) {
        if (this.readonly) {
            throw new IllegalStateException("can't alter readonly IntervalSet");
        }
        int size = this.intervals.size();
        for (int i2 = 0; i2 < size; i2++) {
            Interval interval = this.intervals.get(i2);
            int i3 = interval.a;
            int i4 = interval.b;
            if (i < i3) {
                return;
            }
            if (i == i3 && i == i4) {
                this.intervals.remove(i2);
                return;
            }
            if (i == i3) {
                interval.a++;
                return;
            }
            if (i == i4) {
                interval.b--;
                return;
            }
            if (i > i3 && i < i4) {
                int i5 = interval.b;
                interval.b = i - 1;
                add(i + 1, i5);
            }
        }
    }

    public boolean isReadonly() {
        return this.readonly;
    }

    public void setReadonly(boolean z) {
        this.readonly = z;
    }
}
