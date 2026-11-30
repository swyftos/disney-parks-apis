package com.disney.commerce.hkdlcommercelib.models.ui;

import android.view.View;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.views.HyperionButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BB\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JO\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b\b\u0010\u0015R(\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010\u0017¨\u0006("}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/ButtonConfig;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "title", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "type", "Landroidx/lifecycle/m0;", C4Constants.LogDomain.DEFAULT, "isEnabled", "Lkotlin/Function1;", "Landroid/view/View;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ExtensionFunctionType;", "onClick", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/support/views/HyperionButton$b;Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/support/views/HyperionButton$b;", "component3", "()Landroidx/lifecycle/m0;", "component4", "()Lkotlin/jvm/functions/Function1;", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/support/views/HyperionButton$b;Landroidx/lifecycle/m0;Lkotlin/jvm/functions/Function1;)Lcom/disney/commerce/hkdlcommercelib/models/ui/ButtonConfig;", "toString", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lcom/disney/wdpro/support/views/HyperionButton$b;", "getType", "Landroidx/lifecycle/m0;", "Lkotlin/jvm/functions/Function1;", "getOnClick", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ButtonConfig {
    public static final int $stable = 8;
    private final m0<Boolean> isEnabled;
    private final Function1<View, Unit> onClick;
    private final String title;
    private final HyperionButton.b type;

    /* JADX WARN: Multi-variable type inference failed */
    public ButtonConfig(String str, HyperionButton.b bVar, m0<Boolean> m0Var, Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(bVar, "type");
        Intrinsics.checkNotNullParameter(m0Var, "isEnabled");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        this.title = str;
        this.type = bVar;
        this.isEnabled = m0Var;
        this.onClick = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ButtonConfig copy$default(ButtonConfig buttonConfig, String str, HyperionButton.b bVar, m0 m0Var, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = buttonConfig.title;
        }
        if ((i & 2) != 0) {
            bVar = buttonConfig.type;
        }
        if ((i & 4) != 0) {
            m0Var = buttonConfig.isEnabled;
        }
        if ((i & 8) != 0) {
            function1 = buttonConfig.onClick;
        }
        return buttonConfig.copy(str, bVar, m0Var, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HyperionButton.b getType() {
        return this.type;
    }

    public final m0<Boolean> component3() {
        return this.isEnabled;
    }

    public final Function1<View, Unit> component4() {
        return this.onClick;
    }

    public final ButtonConfig copy(String title, HyperionButton.b type, m0<Boolean> isEnabled, Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new ButtonConfig(title, type, isEnabled, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonConfig)) {
            return false;
        }
        ButtonConfig buttonConfig = (ButtonConfig) other;
        return Intrinsics.areEqual(this.title, buttonConfig.title) && this.type == buttonConfig.type && Intrinsics.areEqual(this.isEnabled, buttonConfig.isEnabled) && Intrinsics.areEqual(this.onClick, buttonConfig.onClick);
    }

    public final Function1<View, Unit> getOnClick() {
        return this.onClick;
    }

    public final String getTitle() {
        return this.title;
    }

    public final HyperionButton.b getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.type.hashCode()) * 31) + this.isEnabled.hashCode()) * 31) + this.onClick.hashCode();
    }

    public final m0<Boolean> isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        return "ButtonConfig(title=" + this.title + ", type=" + this.type + ", isEnabled=" + this.isEnabled + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ ButtonConfig(String str, HyperionButton.b bVar, m0 m0Var, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bVar, (i & 4) != 0 ? new r0(Boolean.TRUE) : m0Var, (i & 8) != 0 ? new Function1() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.a
            public final Object invoke(Object obj) {
                return ButtonConfig._init_$lambda$0((View) obj);
            }
        } : function1);
    }
}
