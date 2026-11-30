package com.disney.wdpro.dinecheckin.walkup.list.adapter;

import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;)V", "holder", "item", "", "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$ViewHolder;Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;)V", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "getCopyProvider", "()Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListAccessibilityItemDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListAccessibilityItemDA.kt\ncom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemAccessibilityDA\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,32:1\n1104#2,3:33\n*S KotlinDebug\n*F\n+ 1 WalkUpListAccessibilityItemDA.kt\ncom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemAccessibilityDA\n*L\n12#1:33,3\n*E\n"})
public final class WalkUpListItemAccessibilityDA implements com.disney.wdpro.commons.adapter.a<WalkUpListItemDA.ViewHolder, WalkUpListItemDA.Model> {
    private static final char DOLLAR_SIGN = '$';

    @NotNull
    private final DineCheckInCopyProvider copyProvider;
    public static final int $stable = 8;

    @Inject
    public WalkUpListItemAccessibilityDA(@NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        this.copyProvider = dineCheckInCopyProvider;
    }

    @NotNull
    public final DineCheckInCopyProvider getCopyProvider() {
        return this.copyProvider;
    }

    public void onBindViewHolderAccessibility(@NotNull WalkUpListItemDA.ViewHolder holder, @NotNull WalkUpListItemDA.Model item) {
        String facetString;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String facetString2 = item.getFacetString();
        int i = 0;
        for (int i2 = 0; i2 < facetString2.length(); i2++) {
            if (facetString2.charAt(i2) == '$') {
                i++;
            }
        }
        int iIndexOf$default = StringsKt.indexOf$default(item.getFacetString(), DOLLAR_SIGN, 0, false, 6, (Object) null);
        holder.getBinding().facetStringTextView.setContentDescription((iIndexOf$default < 0 || (facetString = item.getFacetString()) == null || StringsKt.isBlank(facetString)) ? item.getFacetString() : StringsKt.replaceRange(item.getFacetString(), iIndexOf$default, i + iIndexOf$default, i == 1 ? "1 " + this.copyProvider.getAccessibilityDollarSignSingular() : i + " " + this.copyProvider.getAccessibilityDollarSignPlural()).toString());
    }
}
