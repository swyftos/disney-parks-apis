package gherkin.ast;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Examples extends Node {
    private final String description;
    private final String keyword;
    private final String name;
    private final List tableBody;
    private final TableRow tableHeader;
    private final List tags;

    public Examples(Location location, List<Tag> list, String str, String str2, String str3, TableRow tableRow, List<TableRow> list2) {
        super(location);
        this.tags = Collections.unmodifiableList(list);
        this.keyword = str;
        this.name = str2;
        this.description = str3;
        this.tableHeader = tableRow;
        this.tableBody = list2 != null ? Collections.unmodifiableList(list2) : null;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public List<TableRow> getTableBody() {
        return this.tableBody;
    }

    public TableRow getTableHeader() {
        return this.tableHeader;
    }

    public List<Tag> getTags() {
        return this.tags;
    }
}
