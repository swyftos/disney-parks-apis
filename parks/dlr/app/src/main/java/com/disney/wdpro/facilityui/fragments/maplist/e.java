package com.disney.wdpro.facilityui.fragments.maplist;

import com.google.common.collect.m;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface e<GroupItem, ChildItem> {
    int b(int i);

    void c(List<GroupItem> list, m<String, ChildItem> mVar);

    void d(c cVar, int i, int i2);

    boolean e(c cVar, int i, boolean z);

    void f(c cVar, boolean z, int i);

    void g(com.disney.wdpro.facilityui.fragments.maplist.adapters.e.a aVar, int i, int i2, int i3);

    int getGroupCount();
}
