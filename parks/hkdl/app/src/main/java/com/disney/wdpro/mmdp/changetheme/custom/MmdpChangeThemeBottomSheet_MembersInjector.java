package com.disney.wdpro.mmdp.changetheme.custom;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.mmdp.changetheme.adapter.ChangeThemeAdapter;
import com.disney.wdpro.mmdp.changetheme.custom.scroll.HeaderShadowBehavior;
import com.disney.wdpro.mmdp.changetheme.custom.selection.DesignChoiceChangeHandler;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpChangeThemeBottomSheet_MembersInjector implements bl0.b<MmdpChangeThemeBottomSheet> {
    private final j<MmdpChangeThemeViewModel> bottomSheetModelProvider;
    private final j<HeaderShadowBehavior> headerShadowTogglingHandlerProvider;
    private final j<LinearLayoutManager> recyclerLayoutManagerProvider;
    private final j<ChangeThemeAdapter> recyclerViewAdapterProvider;
    private final j<DesignChoiceChangeHandler> selectionHandlerProvider;

    private MmdpChangeThemeBottomSheet_MembersInjector(j<MmdpChangeThemeViewModel> jVar, j<ChangeThemeAdapter> jVar2, j<LinearLayoutManager> jVar3, j<DesignChoiceChangeHandler> jVar4, j<HeaderShadowBehavior> jVar5) {
        this.bottomSheetModelProvider = jVar;
        this.recyclerViewAdapterProvider = jVar2;
        this.recyclerLayoutManagerProvider = jVar3;
        this.selectionHandlerProvider = jVar4;
        this.headerShadowTogglingHandlerProvider = jVar5;
    }

    public static bl0.b<MmdpChangeThemeBottomSheet> create(j<MmdpChangeThemeViewModel> jVar, j<ChangeThemeAdapter> jVar2, j<LinearLayoutManager> jVar3, j<DesignChoiceChangeHandler> jVar4, j<HeaderShadowBehavior> jVar5) {
        return new MmdpChangeThemeBottomSheet_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectBottomSheetModel(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, MmdpChangeThemeViewModel mmdpChangeThemeViewModel) {
        mmdpChangeThemeBottomSheet.bottomSheetModel = mmdpChangeThemeViewModel;
    }

    public static void injectHeaderShadowTogglingHandler(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, HeaderShadowBehavior headerShadowBehavior) {
        mmdpChangeThemeBottomSheet.headerShadowTogglingHandler = headerShadowBehavior;
    }

    public static void injectRecyclerLayoutManager(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, LinearLayoutManager linearLayoutManager) {
        mmdpChangeThemeBottomSheet.recyclerLayoutManager = linearLayoutManager;
    }

    public static void injectRecyclerViewAdapter(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, ChangeThemeAdapter changeThemeAdapter) {
        mmdpChangeThemeBottomSheet.recyclerViewAdapter = changeThemeAdapter;
    }

    public static void injectSelectionHandler(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet, DesignChoiceChangeHandler designChoiceChangeHandler) {
        mmdpChangeThemeBottomSheet.selectionHandler = designChoiceChangeHandler;
    }

    public void injectMembers(MmdpChangeThemeBottomSheet mmdpChangeThemeBottomSheet) {
        injectBottomSheetModel(mmdpChangeThemeBottomSheet, (MmdpChangeThemeViewModel) this.bottomSheetModelProvider.get());
        injectRecyclerViewAdapter(mmdpChangeThemeBottomSheet, (ChangeThemeAdapter) this.recyclerViewAdapterProvider.get());
        injectRecyclerLayoutManager(mmdpChangeThemeBottomSheet, (LinearLayoutManager) this.recyclerLayoutManagerProvider.get());
        injectSelectionHandler(mmdpChangeThemeBottomSheet, (DesignChoiceChangeHandler) this.selectionHandlerProvider.get());
        injectHeaderShadowTogglingHandler(mmdpChangeThemeBottomSheet, (HeaderShadowBehavior) this.headerShadowTogglingHandlerProvider.get());
    }
}
