package com.disney.wdpro.database.schema;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class Database {
    public final int version;
    private final List<Table> tables = Lists.newArrayList();
    private final List<String> indexes = Lists.newArrayList();

    public Database(int i) {
        this.version = i;
    }

    protected void addIndexes(List list) {
        this.indexes.addAll(list);
    }

    protected Table addTable(Table table) {
        this.tables.add(table);
        return table;
    }

    public List getIndexes() {
        return ImmutableList.copyOf((Collection) this.indexes);
    }

    public List getTables() {
        return ImmutableList.copyOf((Collection) this.tables);
    }
}
