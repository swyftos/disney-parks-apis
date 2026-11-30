package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.compose.ui.components.filters.n, reason: from toString */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ:\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "", "", "id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "enabled", "retainState", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "a", "(Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "f", "Z", "c", "()Z", "e", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FilterToggleModel {
    public static final int $stable = 0;
    private final boolean enabled;

    @Nullable
    private final String id;
    private final boolean retainState;

    @NotNull
    private final String text;

    public FilterToggleModel(@Nullable String str, @NotNull String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str2, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        this.id = str;
        this.text = str2;
        this.enabled = z;
        this.retainState = z2;
    }

    public static /* synthetic */ FilterToggleModel b(FilterToggleModel filterToggleModel, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = filterToggleModel.id;
        }
        if ((i & 2) != 0) {
            str2 = filterToggleModel.text;
        }
        if ((i & 4) != 0) {
            z = filterToggleModel.enabled;
        }
        if ((i & 8) != 0) {
            z2 = filterToggleModel.retainState;
        }
        return filterToggleModel.a(str, str2, z, z2);
    }

    @NotNull
    public final FilterToggleModel a(@Nullable String id, @NotNull String text, boolean enabled, boolean retainState) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return new FilterToggleModel(id, text, enabled, retainState);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getRetainState() {
        return this.retainState;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterToggleModel)) {
            return false;
        }
        FilterToggleModel filterToggleModel = (FilterToggleModel) other;
        return Intrinsics.areEqual(this.id, filterToggleModel.id) && Intrinsics.areEqual(this.text, filterToggleModel.text) && this.enabled == filterToggleModel.enabled && this.retainState == filterToggleModel.retainState;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.id;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.retainState);
    }

    @NotNull
    public String toString() {
        return "FilterToggleModel(id=" + this.id + ", text=" + this.text + ", enabled=" + this.enabled + ", retainState=" + this.retainState + ")";
    }

    public /* synthetic */ FilterToggleModel(String str, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2);
    }
}
