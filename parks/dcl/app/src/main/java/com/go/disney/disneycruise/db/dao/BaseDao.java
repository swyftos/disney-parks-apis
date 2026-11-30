package com.go.disney.disneycruise.db.dao;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface BaseDao<T> {
    void delete(T t);

    void insert(T... tArr);

    void insertAll(List<T> list);
}
