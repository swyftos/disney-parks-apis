package com.disney.wdpro.family_and_friends_ui.ui.view;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "<init>", "(I)V", "getViewType", "()I", "", "shouldFade", "()Z", "fade", "setFade", "(Z)Z", "I", "Z", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFadeRecyclerViewType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FadeRecyclerViewType.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n1#2:20\n*E\n"})
public class FadeRecyclerViewType implements com.disney.wdpro.commons.adapter.g {
    private boolean fade;
    private final int viewType;

    public FadeRecyclerViewType(int i) {
        this.viewType = i;
    }

    public int getViewType() {
        return this.viewType;
    }

    public final boolean setFade(boolean fade) {
        this.fade = fade;
        return fade;
    }

    /* JADX INFO: renamed from: shouldFade, reason: from getter */
    public final boolean getFade() {
        return this.fade;
    }
}
