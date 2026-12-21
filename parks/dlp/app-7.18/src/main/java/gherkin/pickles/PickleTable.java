package gherkin.pickles;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class PickleTable implements Argument {
    private final List rows;

    public PickleTable(List<PickleRow> list) {
        this.rows = Collections.unmodifiableList(list);
    }

    public List<PickleRow> getRows() {
        return this.rows;
    }

    @Override // gherkin.pickles.Argument
    public PickleLocation getLocation() {
        return ((PickleRow) this.rows.get(0)).getCells().get(0).getLocation();
    }
}
