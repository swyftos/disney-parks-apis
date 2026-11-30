package com.disney.wdpro.fastpassui.pulltorefresh.handler;

import android.view.View;
import com.disney.wdpro.fastpassui.pulltorefresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class PtrDefaultHandlerImpl implements PtrHandler {
    public static boolean canChildScrollUp(View view) {
        return view.canScrollVertically(-1);
    }

    public static boolean checkContentCanBePulledDown(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return !canChildScrollUp(view);
    }

    @Override // com.disney.wdpro.fastpassui.pulltorefresh.handler.PtrHandler
    public boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
        return checkContentCanBePulledDown(ptrBaseContainer, view, view2);
    }
}
