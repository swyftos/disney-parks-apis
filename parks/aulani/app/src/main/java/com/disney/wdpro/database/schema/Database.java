package com.disney.wdpro.database.schema;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Database {
    public final int version;
    private final List<Table> tables = Lists.newArrayList();
    private final List<String> indexes = Lists.newArrayList();

    public Database(int i) {
        this.version = i;
    }

    protected <T extends Table> T addTable(T t) {
        this.tables.add(t);
        return t;
    }

    public List<Table> getTables() {
        return ImmutableList.copyOf(this.tables);
    }

    protected void addIndex(String str) {
        this.indexes.add(str);
    }

    protected void addIndexes(List<String> list) {
        this.indexes.addAll(list);
    }

    public List<String> getIndexes() {
        return ImmutableList.copyOf(this.indexes);
    }
}
