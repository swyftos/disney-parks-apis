package com.disney.wdpro.dash;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface Result<E> extends List<E> {
    void addChangeListener(ChangeListener<Result<E>> changeListener);
}
