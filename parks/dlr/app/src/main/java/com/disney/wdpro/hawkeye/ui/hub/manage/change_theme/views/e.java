package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/e;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "newData", "", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;)V", "b", "selection", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/views/HawkeyeColorThemesListView$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {
    public static final int $stable = 8;

    @Nullable
    private HawkeyeColorThemesListView.HawkeyeThemeSelectedData selection;

    @Inject
    public e() {
    }

    public final void a(@NotNull HawkeyeColorThemesListView.HawkeyeThemeSelectedData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.selection = newData;
    }

    public final void b(@NotNull HawkeyeColorThemesListView.HawkeyeThemeSelectedData newData) {
        f selectionUpdatesHandler;
        HawkeyeThemeView.HawkeyeThemeUiModel selectedTheme;
        Intrinsics.checkNotNullParameter(newData, "newData");
        HawkeyeThemeView.HawkeyeThemeUiModel selectedTheme2 = newData.getSelectedTheme();
        HawkeyeColorThemesListView.HawkeyeThemeSelectedData hawkeyeThemeSelectedData = this.selection;
        if (Intrinsics.areEqual(selectedTheme2, hawkeyeThemeSelectedData != null ? hawkeyeThemeSelectedData.getSelectedTheme() : null)) {
            return;
        }
        HawkeyeColorThemesListView.HawkeyeThemeSelectedData hawkeyeThemeSelectedData2 = this.selection;
        if (hawkeyeThemeSelectedData2 == null) {
            this.selection = newData;
        } else {
            if (hawkeyeThemeSelectedData2 != null && (selectedTheme = hawkeyeThemeSelectedData2.getSelectedTheme()) != null) {
                selectedTheme.i(false);
            }
            HawkeyeColorThemesListView.HawkeyeThemeSelectedData hawkeyeThemeSelectedData3 = this.selection;
            if (hawkeyeThemeSelectedData3 != null && (selectionUpdatesHandler = hawkeyeThemeSelectedData3.getSelectionUpdatesHandler()) != null) {
                HawkeyeColorThemesListView.HawkeyeThemeSelectedData hawkeyeThemeSelectedData4 = this.selection;
                selectionUpdatesHandler.g(hawkeyeThemeSelectedData4 != null ? hawkeyeThemeSelectedData4.getSelectedTheme() : null);
            }
        }
        newData.getSelectedTheme().i(true);
        this.selection = newData;
        f selectionUpdatesHandler2 = newData.getSelectionUpdatesHandler();
        if (selectionUpdatesHandler2 != null) {
            selectionUpdatesHandler2.a(newData.getSelectedTheme());
        }
    }
}
