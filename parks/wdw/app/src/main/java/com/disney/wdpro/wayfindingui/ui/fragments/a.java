package com.disney.wdpro.wayfindingui.ui.fragments;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/wayfindingui/ui/fragments/a;", "Lcom/disney/wdpro/facilityui/maps/f;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lcom/disney/wdpro/facilityui/maps/provider/h;", "mapProvider", "Lcom/disney/wdpro/facilityui/maps/s;", "getMapLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/r;Lcom/disney/wdpro/facilityui/maps/provider/h;)Lcom/disney/wdpro/facilityui/maps/s;", "Ls90/o;", "wayfindingUIComponent", "Ls90/o;", "getWayfindingUIComponent", "()Ls90/o;", "setWayfindingUIComponent", "(Ls90/o;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Companion", "a", "wayfinding-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends com.disney.wdpro.facilityui.maps.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    public s90.o wayfindingUIComponent;

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.ui.fragments.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/wayfindingui/ui/fragments/a$a;", "", "<init>", "()V", "Lcom/disney/wdpro/wayfindingui/ui/fragments/a;", "a", "()Lcom/disney/wdpro/wayfindingui/ui/fragments/a;", "wayfinding-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a() {
            return new a();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/disney/wdpro/wayfindingui/ui/fragments/a$b", "Lcom/disney/wdpro/facilityui/maps/s;", "wayfinding-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.facilityui.maps.s {
        b(com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
            super(rVar, hVar);
        }
    }

    @JvmStatic
    @NotNull
    public static final a l0() {
        return INSTANCE.a();
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(@Nullable com.disney.wdpro.facilityui.maps.r mapConfiguration, @Nullable com.disney.wdpro.facilityui.maps.provider.h mapProvider) {
        return new b(mapConfiguration, mapProvider);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(r90.f.txt_screen_name);
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string = getString(r90.i.cb_directions_activity);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(glueTextUtil.c(string));
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
        String string2 = getString(r90.i.cb_directions_activity);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        com.disney.wdpro.support.accessibility.d dVarK = dVar.f(glueTextUtil2.c(string2)).k(r90.i.accessibility_heading_suffix);
        Intrinsics.checkNotNullExpressionValue(dVarK, "appendWithSeparator(...)");
        textView.setContentDescription(dVarK.toString());
        view.findViewById(r90.f.get_directions_title_wrapper).setVisibility(0);
        getLocateMeButton().setVisibility(8);
    }
}
