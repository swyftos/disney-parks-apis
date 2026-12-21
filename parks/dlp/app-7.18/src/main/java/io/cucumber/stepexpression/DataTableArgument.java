package io.cucumber.stepexpression;

import io.cucumber.datatable.DataTable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class DataTableArgument implements Argument {
    private final List argument;
    private final RawTableTransformer tableType;

    DataTableArgument(RawTableTransformer rawTableTransformer, List list) {
        this.tableType = rawTableTransformer;
        this.argument = list;
    }

    @Override // io.cucumber.stepexpression.Argument
    public Object getValue() {
        return this.tableType.transform(this.argument);
    }

    public String getText() {
        return DataTable.create(this.argument).toString();
    }

    public String toString() {
        return "Table:\n" + getText();
    }
}
