package com.disney.wdpro.photopassdownloads.models;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnackBarState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "", "None", "Success", "PartialFailure", "AllFailure", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$AllFailure;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$None;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$PartialFailure;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$Success;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SnackBarState {

    /* JADX INFO: compiled from: SnackBarState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$None;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class None implements SnackBarState {
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            return this == other || (other instanceof None);
        }

        public int hashCode() {
            return 1031904819;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }
    }

    /* JADX INFO: compiled from: SnackBarState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$Success;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success implements SnackBarState {
        public static final Success INSTANCE = new Success();

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return -1595233496;
        }

        public String toString() {
            return "Success";
        }

        private Success() {
        }
    }

    /* JADX INFO: compiled from: SnackBarState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$PartialFailure;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PartialFailure implements SnackBarState {
        public static final PartialFailure INSTANCE = new PartialFailure();

        public boolean equals(Object other) {
            return this == other || (other instanceof PartialFailure);
        }

        public int hashCode() {
            return -966578684;
        }

        public String toString() {
            return "PartialFailure";
        }

        private PartialFailure() {
        }
    }

    /* JADX INFO: compiled from: SnackBarState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/models/SnackBarState$AllFailure;", "Lcom/disney/wdpro/photopassdownloads/models/SnackBarState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllFailure implements SnackBarState {
        public static final AllFailure INSTANCE = new AllFailure();

        public boolean equals(Object other) {
            return this == other || (other instanceof AllFailure);
        }

        public int hashCode() {
            return 1250291556;
        }

        public String toString() {
            return "AllFailure";
        }

        private AllFailure() {
        }
    }
}
