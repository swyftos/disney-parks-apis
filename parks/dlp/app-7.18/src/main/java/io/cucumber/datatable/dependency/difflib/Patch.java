package io.cucumber.datatable.dependency.difflib;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Patch<T> {
    private List deltas = new LinkedList();

    public List<T> applyTo(List<T> list) throws PatchFailedException {
        LinkedList linkedList = new LinkedList(list);
        ListIterator<Delta<T>> listIterator = getDeltas().listIterator(this.deltas.size());
        while (listIterator.hasPrevious()) {
            listIterator.previous().applyTo(linkedList);
        }
        return linkedList;
    }

    public List<T> restore(List<T> list) {
        LinkedList linkedList = new LinkedList(list);
        ListIterator<Delta<T>> listIterator = getDeltas().listIterator(this.deltas.size());
        while (listIterator.hasPrevious()) {
            listIterator.previous().restore(linkedList);
        }
        return linkedList;
    }

    public void addDelta(Delta<T> delta) {
        this.deltas.add(delta);
    }

    public List<Delta<T>> getDeltas() {
        Collections.sort(this.deltas, DeltaComparator.INSTANCE);
        return this.deltas;
    }
}
