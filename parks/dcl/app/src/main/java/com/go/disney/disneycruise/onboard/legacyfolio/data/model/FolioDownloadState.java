package com.go.disney.disneycruise.onboard.legacyfolio.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FolioDownloadState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState;", "", "<init>", "()V", "GuestFolioDownloadSuccess", "GuestFolioDownloadError", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState$GuestFolioDownloadError;", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState$GuestFolioDownloadSuccess;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class FolioDownloadState {
    public /* synthetic */ FolioDownloadState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState$GuestFolioDownloadSuccess;", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState;", "<init>", "()V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GuestFolioDownloadSuccess extends FolioDownloadState {
        public GuestFolioDownloadSuccess() {
            super(null);
        }
    }

    private FolioDownloadState() {
    }

    /* JADX INFO: compiled from: FolioDownloadState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState$GuestFolioDownloadError;", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState;", "<init>", "()V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GuestFolioDownloadError extends FolioDownloadState {
        public GuestFolioDownloadError() {
            super(null);
        }
    }
}
