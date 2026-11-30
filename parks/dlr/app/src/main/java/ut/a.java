package ut;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b7\u0018\u0000 G2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R$\u0010!\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\u0010R$\u0010$\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\u0010R$\u0010'\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u000b\"\u0004\b)\u0010\u0010R$\u0010*\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\r\u001a\u0004\b+\u0010\u000b\"\u0004\b,\u0010\u0010R\"\u0010-\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\bR\"\u00102\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u00100\"\u0004\b4\u0010\bR\"\u00105\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010.\u001a\u0004\b6\u00100\"\u0004\b7\u0010\bR\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u00100\"\u0004\b:\u0010\bR\"\u0010;\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010.\u001a\u0004\b<\u00100\"\u0004\b=\u0010\bR\"\u0010>\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010.\u001a\u0004\b?\u00100\"\u0004\b@\u0010\bR\"\u0010A\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010.\u001a\u0004\bB\u00100\"\u0004\bC\u0010\bR\"\u0010D\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010.\u001a\u0004\bE\u00100\"\u0004\bF\u0010\b¨\u0006H"}, d2 = {"Lut/a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "pageHeaderIndex", StringUtils.EMPTY, "a", "(I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "sectorHeader", "Ljava/lang/String;", "getSectorHeader", "setSectorHeader", "(Ljava/lang/String;)V", StringUtils.EMPTY, "pageByteValue1", "[B", "b", "()[B", "e", "([B)V", "pageByteValue2", "getPageByteValue2", "setPageByteValue2", "pageByteValue3", "getPageByteValue3", "setPageByteValue3", "pageByteValue4", "getPageByteValue4", "setPageByteValue4", "pageValue1", "getPageValue1", "setPageValue1", "pageValue2", "getPageValue2", "setPageValue2", "pageValue3", "getPageValue3", "setPageValue3", "pageValue4", "getPageValue4", "setPageValue4", "pageConversion1", "I", "c", "()I", "f", "pageConversion2", "getPageConversion2", "setPageConversion2", "pageConversion3", "getPageConversion3", "setPageConversion3", "pageConversion4", "getPageConversion4", "setPageConversion4", "pageIndex1", "d", "g", "pageIndex2", "getPageIndex2", "setPageIndex2", "pageIndex3", "getPageIndex3", "setPageIndex3", "pageIndex4", "getPageIndex4", "setPageIndex4", "Companion", "hawkeye-headless-nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int MULC_MAX_SECTORS = 11;

    @NotNull
    public static final String MULC_NAME = "Mifare UltraLight C";
    public static final int MULC_PAGES_IN_SECTOR = 4;
    public static final int MULC_PAGE_COUNT = 44;
    public static final int MULC_PAGE_COUNT_ALT = 42;
    public static final int MULC_PAGE_HEADER_LAST_ALT = 10;

    @NotNull
    public static final String MULC_STORAGE_CAPACITY = "192 bytes";

    @NotNull
    public static final String MULC_STORAGE_CAPACITY_ALT = "168 bytes";

    @Nullable
    private byte[] pageByteValue1;

    @Nullable
    private byte[] pageByteValue2;

    @Nullable
    private byte[] pageByteValue3;

    @Nullable
    private byte[] pageByteValue4;
    private int pageConversion1;
    private int pageConversion2;
    private int pageConversion3;
    private int pageConversion4;
    private int pageIndex1;
    private int pageIndex2;
    private int pageIndex3;
    private int pageIndex4;

    @Nullable
    private String pageValue1;

    @Nullable
    private String pageValue2;

    @Nullable
    private String pageValue3;

    @Nullable
    private String pageValue4;

    @Nullable
    private String sectorHeader;

    public final void a(int pageHeaderIndex) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("Page %s to %s", Arrays.copyOf(new Object[]{Integer.valueOf(pageHeaderIndex * 4), Integer.valueOf(((pageHeaderIndex + 1) * 4) - 1)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.sectorHeader = str;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final byte[] getPageByteValue1() {
        return this.pageByteValue1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPageConversion1() {
        return this.pageConversion1;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPageIndex1() {
        return this.pageIndex1;
    }

    public final void e(@Nullable byte[] bArr) {
        this.pageByteValue1 = bArr;
    }

    public final void f(int i) {
        this.pageConversion1 = i;
    }

    public final void g(int i) {
        this.pageIndex1 = i;
    }

    @NotNull
    public String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("nfc mulc: sectorHeader: %s, \n\t            page1: %s, %s, \n\t            page2: %s, %s, \n\t            page3: %s, %s, \n\t            page4: %s, %s, \n\t            pageIndex1: %s, pageIndex2: %s, pageIndex3: %s, pageIndex4: %s ", Arrays.copyOf(new Object[]{this.sectorHeader, this.pageValue1, Integer.valueOf(this.pageConversion1), this.pageValue2, Integer.valueOf(this.pageConversion2), this.pageValue3, Integer.valueOf(this.pageConversion3), this.pageValue4, Integer.valueOf(this.pageConversion4), Integer.valueOf(this.pageIndex1), Integer.valueOf(this.pageIndex2), Integer.valueOf(this.pageIndex3), Integer.valueOf(this.pageIndex4)}, 13));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
