package com.disney.wdpro.dine.mvvm.guestpolicies;

import hy.c;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel;", "Ljava/io/Serializable;", "policies", "", "Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel$Policy;", "<init>", "(Ljava/util/List;)V", "getPolicies", "()Ljava/util/List;", "Companion", "Policy", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestPoliciesModel implements Serializable {
    private static final long serialVersionUID = 1;

    @NotNull
    private final List<Policy> policies;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/guestpolicies/GuestPoliciesModel$Policy;", "Ljava/io/Serializable;", c.CATEGORY, "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getText", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Policy implements Serializable {
        private static final long serialVersionUID = 1;

        @NotNull
        private final String category;

        @NotNull
        private final String text;

        public Policy(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, c.CATEGORY);
            Intrinsics.checkNotNullParameter(str2, "text");
            this.category = str;
            this.text = str2;
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }
    }

    public GuestPoliciesModel(@NotNull List<Policy> list) {
        Intrinsics.checkNotNullParameter(list, "policies");
        this.policies = list;
    }

    @NotNull
    public final List<Policy> getPolicies() {
        return this.policies;
    }
}
