package com.disney.commerce.hkdlcommercelib.features.linktable;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;", C4Constants.LogDomain.DEFAULT, "Linked", "PendingToLink", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$Linked;", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$PendingToLink;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LinkTableUiState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$Linked;", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;", "tableNumber", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getTableNumber", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Linked implements LinkTableUiState {
        public static final int $stable = 0;
        private final String tableNumber;

        /* JADX WARN: Illegal instructions before constructor call */
        public Linked() {
            String str = null;
            this(str, 1, str);
        }

        public static /* synthetic */ Linked copy$default(Linked linked, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linked.tableNumber;
            }
            return linked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTableNumber() {
            return this.tableNumber;
        }

        public final Linked copy(String tableNumber) {
            Intrinsics.checkNotNullParameter(tableNumber, "tableNumber");
            return new Linked(tableNumber);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Linked) && Intrinsics.areEqual(this.tableNumber, ((Linked) other).tableNumber);
        }

        public final String getTableNumber() {
            return this.tableNumber;
        }

        public int hashCode() {
            return this.tableNumber.hashCode();
        }

        public String toString() {
            return "Linked(tableNumber=" + this.tableNumber + ")";
        }

        public Linked(String str) {
            Intrinsics.checkNotNullParameter(str, "tableNumber");
            this.tableNumber = str;
        }

        public /* synthetic */ Linked(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$PendingToLink;", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;", "isShowAlert", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class PendingToLink implements LinkTableUiState {
        public static final int $stable = 0;
        private final boolean isShowAlert;

        public PendingToLink() {
            this(false, 1, null);
        }

        public static /* synthetic */ PendingToLink copy$default(PendingToLink pendingToLink, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = pendingToLink.isShowAlert;
            }
            return pendingToLink.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsShowAlert() {
            return this.isShowAlert;
        }

        public final PendingToLink copy(boolean isShowAlert) {
            return new PendingToLink(isShowAlert);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PendingToLink) && this.isShowAlert == ((PendingToLink) other).isShowAlert;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isShowAlert);
        }

        public final boolean isShowAlert() {
            return this.isShowAlert;
        }

        public String toString() {
            return "PendingToLink(isShowAlert=" + this.isShowAlert + ")";
        }

        public PendingToLink(boolean z) {
            this.isShowAlert = z;
        }

        public /* synthetic */ PendingToLink(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }
}
