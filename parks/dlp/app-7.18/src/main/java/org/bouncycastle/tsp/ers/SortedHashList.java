package org.bouncycastle.tsp.ers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class SortedHashList {
    private static final Comparator hashComp = new ByteArrayComparator();
    private final LinkedList baseList = new LinkedList();

    public void add(byte[] bArr) {
        if (this.baseList.size() == 0 || hashComp.compare(bArr, this.baseList.get(0)) < 0) {
            this.baseList.addFirst(bArr);
            return;
        }
        int i = 1;
        while (i < this.baseList.size() && hashComp.compare(this.baseList.get(i), bArr) <= 0) {
            i++;
        }
        int size = this.baseList.size();
        LinkedList linkedList = this.baseList;
        if (i == size) {
            linkedList.add(bArr);
        } else {
            linkedList.add(i, bArr);
        }
    }

    public List<byte[]> toList() {
        return new ArrayList(this.baseList);
    }
}
