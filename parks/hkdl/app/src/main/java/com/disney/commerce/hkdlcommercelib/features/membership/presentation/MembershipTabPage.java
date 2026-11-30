package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.runtime.Composer;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabPage;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "title", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "content", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "component1", "()Ljava/lang/String;", "component2", "()Lkotlin/jvm/functions/Function2;", "copy", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabPage;", "toString", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "Lkotlin/jvm/functions/Function2;", "getContent", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MembershipTabPage {
    public static final int $stable = 0;
    private final Function2<Composer, Integer, Unit> content;
    private final String title;

    public MembershipTabPage(String str, Function2<? super Composer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function2, "content");
        this.title = str;
        this.content = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MembershipTabPage copy$default(MembershipTabPage membershipTabPage, String str, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = membershipTabPage.title;
        }
        if ((i & 2) != 0) {
            function2 = membershipTabPage.content;
        }
        return membershipTabPage.copy(str, function2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Function2<Composer, Integer, Unit> component2() {
        return this.content;
    }

    public final MembershipTabPage copy(String title, Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        return new MembershipTabPage(title, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MembershipTabPage)) {
            return false;
        }
        MembershipTabPage membershipTabPage = (MembershipTabPage) other;
        return Intrinsics.areEqual(this.title, membershipTabPage.title) && Intrinsics.areEqual(this.content, membershipTabPage.content);
    }

    public final Function2<Composer, Integer, Unit> getContent() {
        return this.content;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.content.hashCode();
    }

    public String toString() {
        return "MembershipTabPage(title=" + this.title + ", content=" + this.content + ")";
    }
}
