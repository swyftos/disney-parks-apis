package io.cucumber.datatable;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class DiffableRow {
    private final List convertedRow;
    final List row;

    DiffableRow(List list, List list2) {
        this.row = list;
        this.convertedRow = list2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.convertedRow.equals(((DiffableRow) obj).convertedRow);
    }

    public int hashCode() {
        return this.convertedRow.hashCode();
    }
}
