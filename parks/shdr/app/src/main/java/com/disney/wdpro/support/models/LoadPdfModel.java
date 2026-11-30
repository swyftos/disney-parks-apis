package com.disney.wdpro.support.models;

import android.net.Uri;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.github.barteksc.pdfviewer.source.DocumentSource;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003Je\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/disney/wdpro/support/models/LoadPdfModel;", "Ljava/io/Serializable;", "loadPdfType", "Lcom/disney/wdpro/support/models/LoadPdfType;", "pdfFileTag", "", "pdfStr", "pdfFile", "Ljava/io/File;", "pdfUri", "Landroid/net/Uri;", "pdfBytes", "", "pdfStream", "Ljava/io/InputStream;", "pdfDocSource", "Lcom/github/barteksc/pdfviewer/source/DocumentSource;", "<init>", "(Lcom/disney/wdpro/support/models/LoadPdfType;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Landroid/net/Uri;[BLjava/io/InputStream;Lcom/github/barteksc/pdfviewer/source/DocumentSource;)V", "getLoadPdfType", "()Lcom/disney/wdpro/support/models/LoadPdfType;", "getPdfFileTag", "()Ljava/lang/String;", "getPdfStr", "getPdfFile", "()Ljava/io/File;", "getPdfUri", "()Landroid/net/Uri;", "getPdfBytes", "()[B", "getPdfStream", "()Ljava/io/InputStream;", "getPdfDocSource", "()Lcom/github/barteksc/pdfviewer/source/DocumentSource;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LoadPdfModel implements Serializable {
    private final LoadPdfType loadPdfType;
    private final byte[] pdfBytes;
    private final DocumentSource pdfDocSource;
    private final File pdfFile;
    private final String pdfFileTag;
    private final String pdfStr;
    private final InputStream pdfStream;
    private final Uri pdfUri;

    public LoadPdfModel(LoadPdfType loadPdfType, String pdfFileTag, String str, File file, Uri uri, byte[] bArr, InputStream inputStream, DocumentSource documentSource) {
        Intrinsics.checkNotNullParameter(loadPdfType, "loadPdfType");
        Intrinsics.checkNotNullParameter(pdfFileTag, "pdfFileTag");
        this.loadPdfType = loadPdfType;
        this.pdfFileTag = pdfFileTag;
        this.pdfStr = str;
        this.pdfFile = file;
        this.pdfUri = uri;
        this.pdfBytes = bArr;
        this.pdfStream = inputStream;
        this.pdfDocSource = documentSource;
    }

    public static /* synthetic */ LoadPdfModel copy$default(LoadPdfModel loadPdfModel, LoadPdfType loadPdfType, String str, String str2, File file, Uri uri, byte[] bArr, InputStream inputStream, DocumentSource documentSource, int i, Object obj) {
        if ((i & 1) != 0) {
            loadPdfType = loadPdfModel.loadPdfType;
        }
        if ((i & 2) != 0) {
            str = loadPdfModel.pdfFileTag;
        }
        if ((i & 4) != 0) {
            str2 = loadPdfModel.pdfStr;
        }
        if ((i & 8) != 0) {
            file = loadPdfModel.pdfFile;
        }
        if ((i & 16) != 0) {
            uri = loadPdfModel.pdfUri;
        }
        if ((i & 32) != 0) {
            bArr = loadPdfModel.pdfBytes;
        }
        if ((i & 64) != 0) {
            inputStream = loadPdfModel.pdfStream;
        }
        if ((i & 128) != 0) {
            documentSource = loadPdfModel.pdfDocSource;
        }
        InputStream inputStream2 = inputStream;
        DocumentSource documentSource2 = documentSource;
        Uri uri2 = uri;
        byte[] bArr2 = bArr;
        return loadPdfModel.copy(loadPdfType, str, str2, file, uri2, bArr2, inputStream2, documentSource2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LoadPdfType getLoadPdfType() {
        return this.loadPdfType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPdfFileTag() {
        return this.pdfFileTag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPdfStr() {
        return this.pdfStr;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final File getPdfFile() {
        return this.pdfFile;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Uri getPdfUri() {
        return this.pdfUri;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final byte[] getPdfBytes() {
        return this.pdfBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final InputStream getPdfStream() {
        return this.pdfStream;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DocumentSource getPdfDocSource() {
        return this.pdfDocSource;
    }

    public final LoadPdfModel copy(LoadPdfType loadPdfType, String pdfFileTag, String pdfStr, File pdfFile, Uri pdfUri, byte[] pdfBytes, InputStream pdfStream, DocumentSource pdfDocSource) {
        Intrinsics.checkNotNullParameter(loadPdfType, "loadPdfType");
        Intrinsics.checkNotNullParameter(pdfFileTag, "pdfFileTag");
        return new LoadPdfModel(loadPdfType, pdfFileTag, pdfStr, pdfFile, pdfUri, pdfBytes, pdfStream, pdfDocSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadPdfModel)) {
            return false;
        }
        LoadPdfModel loadPdfModel = (LoadPdfModel) other;
        return this.loadPdfType == loadPdfModel.loadPdfType && Intrinsics.areEqual(this.pdfFileTag, loadPdfModel.pdfFileTag) && Intrinsics.areEqual(this.pdfStr, loadPdfModel.pdfStr) && Intrinsics.areEqual(this.pdfFile, loadPdfModel.pdfFile) && Intrinsics.areEqual(this.pdfUri, loadPdfModel.pdfUri) && Intrinsics.areEqual(this.pdfBytes, loadPdfModel.pdfBytes) && Intrinsics.areEqual(this.pdfStream, loadPdfModel.pdfStream) && Intrinsics.areEqual(this.pdfDocSource, loadPdfModel.pdfDocSource);
    }

    public final LoadPdfType getLoadPdfType() {
        return this.loadPdfType;
    }

    public final byte[] getPdfBytes() {
        return this.pdfBytes;
    }

    public final DocumentSource getPdfDocSource() {
        return this.pdfDocSource;
    }

    public final File getPdfFile() {
        return this.pdfFile;
    }

    public final String getPdfFileTag() {
        return this.pdfFileTag;
    }

    public final String getPdfStr() {
        return this.pdfStr;
    }

    public final InputStream getPdfStream() {
        return this.pdfStream;
    }

    public final Uri getPdfUri() {
        return this.pdfUri;
    }

    public int hashCode() {
        int iHashCode = ((this.loadPdfType.hashCode() * 31) + this.pdfFileTag.hashCode()) * 31;
        String str = this.pdfStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        File file = this.pdfFile;
        int iHashCode3 = (iHashCode2 + (file == null ? 0 : file.hashCode())) * 31;
        Uri uri = this.pdfUri;
        int iHashCode4 = (iHashCode3 + (uri == null ? 0 : uri.hashCode())) * 31;
        byte[] bArr = this.pdfBytes;
        int iHashCode5 = (iHashCode4 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        InputStream inputStream = this.pdfStream;
        int iHashCode6 = (iHashCode5 + (inputStream == null ? 0 : inputStream.hashCode())) * 31;
        DocumentSource documentSource = this.pdfDocSource;
        return iHashCode6 + (documentSource != null ? documentSource.hashCode() : 0);
    }

    public String toString() {
        return "LoadPdfModel(loadPdfType=" + this.loadPdfType + ", pdfFileTag=" + this.pdfFileTag + ", pdfStr=" + this.pdfStr + ", pdfFile=" + this.pdfFile + ", pdfUri=" + this.pdfUri + ", pdfBytes=" + Arrays.toString(this.pdfBytes) + ", pdfStream=" + this.pdfStream + ", pdfDocSource=" + this.pdfDocSource + ")";
    }
}
