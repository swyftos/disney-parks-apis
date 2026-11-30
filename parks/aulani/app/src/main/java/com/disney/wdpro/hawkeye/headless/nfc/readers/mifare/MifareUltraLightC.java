package com.disney.wdpro.hawkeye.headless.nfc.readers.mifare;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: MifareUltraLightC.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013J\u000e\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020\u0013J\b\u0010E\u001a\u00020.H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010!\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010$\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017R\u001a\u0010'\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010*\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\u001c\u00106\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u001c\u00109\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00100\"\u0004\b;\u00102R\u001c\u0010<\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00100\"\u0004\b>\u00102¨\u0006G"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/readers/mifare/MifareUltraLightC;", "", "()V", "pageByteValue1", "", "getPageByteValue1", "()[B", "setPageByteValue1", "([B)V", "pageByteValue2", "getPageByteValue2", "setPageByteValue2", "pageByteValue3", "getPageByteValue3", "setPageByteValue3", "pageByteValue4", "getPageByteValue4", "setPageByteValue4", "pageConversion1", "", "getPageConversion1", "()I", "setPageConversion1", "(I)V", "pageConversion2", "getPageConversion2", "setPageConversion2", "pageConversion3", "getPageConversion3", "setPageConversion3", "pageConversion4", "getPageConversion4", "setPageConversion4", "pageIndex1", "getPageIndex1", "setPageIndex1", "pageIndex2", "getPageIndex2", "setPageIndex2", "pageIndex3", "getPageIndex3", "setPageIndex3", "pageIndex4", "getPageIndex4", "setPageIndex4", "pageValue1", "", "getPageValue1", "()Ljava/lang/String;", "setPageValue1", "(Ljava/lang/String;)V", "pageValue2", "getPageValue2", "setPageValue2", "pageValue3", "getPageValue3", "setPageValue3", "pageValue4", "getPageValue4", "setPageValue4", "sectorHeader", "getSectorHeader", "setSectorHeader", "createAltHeader", "", "startPageHeaderIndex", "endPageHeaderIndex", "createHeader", "pageHeaderIndex", "toString", "Companion", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MifareUltraLightC {
    public static final int MULC_MAX_SECTORS = 11;
    public static final String MULC_NAME = "Mifare UltraLight C";
    public static final int MULC_PAGES_IN_SECTOR = 4;
    public static final int MULC_PAGE_COUNT = 44;
    public static final int MULC_PAGE_COUNT_ALT = 42;
    public static final int MULC_PAGE_HEADER_LAST_ALT = 10;
    public static final String MULC_STORAGE_CAPACITY = "192 bytes";
    public static final String MULC_STORAGE_CAPACITY_ALT = "168 bytes";
    private byte[] pageByteValue1;
    private byte[] pageByteValue2;
    private byte[] pageByteValue3;
    private byte[] pageByteValue4;
    private int pageConversion1;
    private int pageConversion2;
    private int pageConversion3;
    private int pageConversion4;
    private int pageIndex1;
    private int pageIndex2;
    private int pageIndex3;
    private int pageIndex4;
    private String pageValue1;
    private String pageValue2;
    private String pageValue3;
    private String pageValue4;
    private String sectorHeader;

    public final String getSectorHeader() {
        return this.sectorHeader;
    }

    public final void setSectorHeader(String str) {
        this.sectorHeader = str;
    }

    public final byte[] getPageByteValue1() {
        return this.pageByteValue1;
    }

    public final void setPageByteValue1(byte[] bArr) {
        this.pageByteValue1 = bArr;
    }

    public final byte[] getPageByteValue2() {
        return this.pageByteValue2;
    }

    public final void setPageByteValue2(byte[] bArr) {
        this.pageByteValue2 = bArr;
    }

    public final byte[] getPageByteValue3() {
        return this.pageByteValue3;
    }

    public final void setPageByteValue3(byte[] bArr) {
        this.pageByteValue3 = bArr;
    }

    public final byte[] getPageByteValue4() {
        return this.pageByteValue4;
    }

    public final void setPageByteValue4(byte[] bArr) {
        this.pageByteValue4 = bArr;
    }

    public final String getPageValue1() {
        return this.pageValue1;
    }

    public final void setPageValue1(String str) {
        this.pageValue1 = str;
    }

    public final String getPageValue2() {
        return this.pageValue2;
    }

    public final void setPageValue2(String str) {
        this.pageValue2 = str;
    }

    public final String getPageValue3() {
        return this.pageValue3;
    }

    public final void setPageValue3(String str) {
        this.pageValue3 = str;
    }

    public final String getPageValue4() {
        return this.pageValue4;
    }

    public final void setPageValue4(String str) {
        this.pageValue4 = str;
    }

    public final int getPageConversion1() {
        return this.pageConversion1;
    }

    public final void setPageConversion1(int i) {
        this.pageConversion1 = i;
    }

    public final int getPageConversion2() {
        return this.pageConversion2;
    }

    public final void setPageConversion2(int i) {
        this.pageConversion2 = i;
    }

    public final int getPageConversion3() {
        return this.pageConversion3;
    }

    public final void setPageConversion3(int i) {
        this.pageConversion3 = i;
    }

    public final int getPageConversion4() {
        return this.pageConversion4;
    }

    public final void setPageConversion4(int i) {
        this.pageConversion4 = i;
    }

    public final int getPageIndex1() {
        return this.pageIndex1;
    }

    public final void setPageIndex1(int i) {
        this.pageIndex1 = i;
    }

    public final int getPageIndex2() {
        return this.pageIndex2;
    }

    public final void setPageIndex2(int i) {
        this.pageIndex2 = i;
    }

    public final int getPageIndex3() {
        return this.pageIndex3;
    }

    public final void setPageIndex3(int i) {
        this.pageIndex3 = i;
    }

    public final int getPageIndex4() {
        return this.pageIndex4;
    }

    public final void setPageIndex4(int i) {
        this.pageIndex4 = i;
    }

    public final void createHeader(int pageHeaderIndex) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Page %s to %s", Arrays.copyOf(new Object[]{Integer.valueOf(pageHeaderIndex * 4), Integer.valueOf(((pageHeaderIndex + 1) * 4) - 1)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        this.sectorHeader = str;
    }

    public final void createAltHeader(int startPageHeaderIndex, int endPageHeaderIndex) {
        this.sectorHeader = "Page " + (startPageHeaderIndex * 4) + " to " + endPageHeaderIndex;
    }

    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("nfc mulc: sectorHeader: %s, \n\t            page1: %s, %s, \n\t            page2: %s, %s, \n\t            page3: %s, %s, \n\t            page4: %s, %s, \n\t            pageIndex1: %s, pageIndex2: %s, pageIndex3: %s, pageIndex4: %s ", Arrays.copyOf(new Object[]{this.sectorHeader, this.pageValue1, Integer.valueOf(this.pageConversion1), this.pageValue2, Integer.valueOf(this.pageConversion2), this.pageValue3, Integer.valueOf(this.pageConversion3), this.pageValue4, Integer.valueOf(this.pageConversion4), Integer.valueOf(this.pageIndex1), Integer.valueOf(this.pageIndex2), Integer.valueOf(this.pageIndex3), Integer.valueOf(this.pageIndex4)}, 13));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }
}
