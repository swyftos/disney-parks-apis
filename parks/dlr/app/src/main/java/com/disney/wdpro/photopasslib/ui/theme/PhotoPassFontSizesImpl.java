package com.disney.wdpro.photopasslib.ui.theme;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.w;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizesImpl;", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "<init>", "()V", "Lx3/v;", "toolbarTitle", "J", "getToolbarTitle-XSAIIZE", "()J", "titleLarge", "getTitleLarge-XSAIIZE", "titleMedium", "getTitleMedium-XSAIIZE", "titleSmall", "getTitleSmall-XSAIIZE", "contentLarge", "getContentLarge-XSAIIZE", "contentMedium", "getContentMedium-XSAIIZE", "contentSmall", "getContentSmall-XSAIIZE", "buttonLarge", "getButtonLarge-XSAIIZE", "buttonMedium", "getButtonMedium-XSAIIZE", "buttonSmall", "getButtonSmall-XSAIIZE", "lineHeightMedium", "getLineHeightMedium-XSAIIZE", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassFontSizesImpl implements PhotoPassFontSizes {
    public static final int $stable = 0;

    @NotNull
    public static final PhotoPassFontSizesImpl INSTANCE = new PhotoPassFontSizesImpl();
    private static final long toolbarTitle = w.i(16);
    private static final long titleLarge = w.i(20);
    private static final long titleMedium = w.i(18);
    private static final long titleSmall = w.i(16);
    private static final long contentLarge = w.i(16);
    private static final long contentMedium = w.i(14);
    private static final long contentSmall = w.i(12);
    private static final long buttonLarge = w.i(18);
    private static final long buttonMedium = w.i(16);
    private static final long buttonSmall = w.i(14);
    private static final long lineHeightMedium = w.i(16);

    private PhotoPassFontSizesImpl() {
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getButtonLarge-XSAIIZE */
    public long mo444getButtonLargeXSAIIZE() {
        return buttonLarge;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getButtonMedium-XSAIIZE */
    public long mo445getButtonMediumXSAIIZE() {
        return buttonMedium;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getButtonSmall-XSAIIZE */
    public long mo446getButtonSmallXSAIIZE() {
        return buttonSmall;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getContentLarge-XSAIIZE */
    public long mo447getContentLargeXSAIIZE() {
        return contentLarge;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getContentMedium-XSAIIZE */
    public long mo448getContentMediumXSAIIZE() {
        return contentMedium;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getContentSmall-XSAIIZE */
    public long mo449getContentSmallXSAIIZE() {
        return contentSmall;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getLineHeightMedium-XSAIIZE */
    public long mo450getLineHeightMediumXSAIIZE() {
        return lineHeightMedium;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getTitleLarge-XSAIIZE */
    public long mo451getTitleLargeXSAIIZE() {
        return titleLarge;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getTitleMedium-XSAIIZE */
    public long mo452getTitleMediumXSAIIZE() {
        return titleMedium;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getTitleSmall-XSAIIZE */
    public long mo453getTitleSmallXSAIIZE() {
        return titleSmall;
    }

    @Override // com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes
    /* JADX INFO: renamed from: getToolbarTitle-XSAIIZE */
    public long mo454getToolbarTitleXSAIIZE() {
        return toolbarTitle;
    }
}
