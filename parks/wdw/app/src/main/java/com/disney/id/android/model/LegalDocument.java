package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/model/LegalDocument;", C4Constants.LogDomain.DEFAULT, "documentCode", C4Constants.LogDomain.DEFAULT, "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getDocumentCode", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LegalDocument {
    public static final int $stable = 0;

    @SerializedName("documentCode")
    @Nullable
    private final String documentCode;

    @SerializedName("title")
    @Nullable
    private final String title;

    public LegalDocument(@Nullable String str, @Nullable String str2) {
        this.documentCode = str;
        this.title = str2;
    }

    public static /* synthetic */ LegalDocument copy$default(LegalDocument legalDocument, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = legalDocument.documentCode;
        }
        if ((i & 2) != 0) {
            str2 = legalDocument.title;
        }
        return legalDocument.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDocumentCode() {
        return this.documentCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final LegalDocument copy(@Nullable String documentCode, @Nullable String title) {
        return new LegalDocument(documentCode, title);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalDocument)) {
            return false;
        }
        LegalDocument legalDocument = (LegalDocument) other;
        return Intrinsics.areEqual(this.documentCode, legalDocument.documentCode) && Intrinsics.areEqual(this.title, legalDocument.title);
    }

    @Nullable
    public final String getDocumentCode() {
        return this.documentCode;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.documentCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LegalDocument(documentCode=" + this.documentCode + ", title=" + this.title + ")";
    }
}
