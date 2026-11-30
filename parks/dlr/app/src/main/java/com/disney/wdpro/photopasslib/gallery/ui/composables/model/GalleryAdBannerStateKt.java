package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopass.services.dto.CBCustomizableText;
import com.disney.wdpro.photopass.services.dto.CBCustomizableTextStyle;
import com.disney.wdpro.photopass.services.dto.CBGalleryBanner;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBPhotoPassStyle;
import com.disney.wdpro.photopass.services.dto.CBStyleableCTA;
import com.disney.wdpro.photopasslib.ui.extentions.StringExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import u3.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u00020\u0017*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;", "toGalleryPromoBannerState", "(Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;", "Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "toTextConfig", "(Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotoPassStyle;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerStyledSpan;", "toStyledSpan", "(Lcom/disney/wdpro/photopass/services/dto/CBPhotoPassStyle;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerStyledSpan;", "Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "toCtaConfig", "(Lcom/disney/wdpro/photopass/services/dto/CBStyleableCTA;)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "", "Ln3/e0;", "toFontWeight", "(Ljava/lang/String;)Ln3/e0;", "Ln3/z;", "toFontStyle", "(Ljava/lang/String;)I", "Lu3/j;", "toTextAlign", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGalleryAdBannerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryAdBannerState.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1#2:222\n1#2:233\n1617#3,9:223\n1869#3:232\n1870#3:234\n1626#3:235\n*S KotlinDebug\n*F\n+ 1 GalleryAdBannerState.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerStateKt\n*L\n161#1:233\n161#1:223,9\n161#1:232\n161#1:234\n161#1:235\n*E\n"})
public final class GalleryAdBannerStateKt {
    private static final AdBannerCtaConfig toCtaConfig(CBStyleableCTA cBStyleableCTA) {
        String title = cBStyleableCTA.getTitle();
        if (title != null) {
            String str = title.length() > 0 ? title : null;
            if (str != null) {
                String textColor = cBStyleableCTA.getTextColor();
                PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
                long jM429toComposeColor4WTKRHQ = StringExtensionsKt.m429toComposeColor4WTKRHQ(textColor, photoPassGalleryColors.m471getPromoBannerDefaultText0d7_KjU());
                long jM429toComposeColor4WTKRHQ2 = StringExtensionsKt.m429toComposeColor4WTKRHQ(cBStyleableCTA.getBackgroundColor(), photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU());
                Float size = cBStyleableCTA.getSize();
                float fFloatValue = size != null ? size.floatValue() : 12.0f;
                e0 fontWeight = toFontWeight(cBStyleableCTA.getStyle());
                GalleryBannerPosition galleryBannerPositionFrom = GalleryBannerPosition.INSTANCE.from(cBStyleableCTA.getPosition());
                boolean zAreEqual = Intrinsics.areEqual(cBStyleableCTA.getActive(), Boolean.TRUE);
                String navigateTo = cBStyleableCTA.getNavigateTo();
                String str2 = (navigateTo == null || navigateTo.length() <= 0) ? null : navigateTo;
                String type = cBStyleableCTA.getType();
                return new AdBannerCtaConfig(str, jM429toComposeColor4WTKRHQ, jM429toComposeColor4WTKRHQ2, fFloatValue, fontWeight, galleryBannerPositionFrom, zAreEqual, str2, (type == null || type.length() <= 0) ? null : type, null);
            }
        }
        return null;
    }

    private static final int toFontStyle(String str) {
        int style = CBCustomizableTextStyle.Companion.getStyle(str);
        return (style == 2 || style == 3) ? z.b.a() : z.b.b();
    }

    private static final e0 toFontWeight(String str) {
        int style = CBCustomizableTextStyle.Companion.getStyle(str);
        return (style == 1 || style == 3) ? e0.b.b() : e0.b.f();
    }

    @NotNull
    public static final GalleryAdBannerState toGalleryPromoBannerState(@NotNull CBGalleryBanner cBGalleryBanner) {
        String src;
        Intrinsics.checkNotNullParameter(cBGalleryBanner, "<this>");
        CBMedia backgroundImage = cBGalleryBanner.getBackgroundImage();
        String str = (backgroundImage == null || (src = backgroundImage.getSrc()) == null || src.length() <= 0) ? null : src;
        CBCustomizableText title = cBGalleryBanner.getTitle();
        AdBannerTextConfig textConfig = title != null ? toTextConfig(title) : null;
        CBCustomizableText description = cBGalleryBanner.getDescription();
        AdBannerTextConfig textConfig2 = description != null ? toTextConfig(description) : null;
        CBStyleableCTA cta = cBGalleryBanner.getCta();
        AdBannerCtaConfig ctaConfig = cta != null ? toCtaConfig(cta) : null;
        String deeplink = cBGalleryBanner.getDeeplink();
        String str2 = (deeplink == null || deeplink.length() <= 0) ? null : deeplink;
        String deeplinkType = cBGalleryBanner.getDeeplinkType();
        return new GalleryAdBannerState(str, textConfig, textConfig2, ctaConfig, str2, (deeplinkType == null || deeplinkType.length() <= 0) ? null : deeplinkType);
    }

    private static final AdBannerStyledSpan toStyledSpan(CBPhotoPassStyle cBPhotoPassStyle) {
        String text = cBPhotoPassStyle.getText();
        if (text != null) {
            String str = text.length() > 0 ? text : null;
            if (str != null) {
                Float size = cBPhotoPassStyle.getSize();
                e0 fontWeight = cBPhotoPassStyle.getStyle() != null ? toFontWeight(cBPhotoPassStyle.getStyle()) : null;
                z zVarC = z.c(toFontStyle(cBPhotoPassStyle.getStyle()));
                zVarC.i();
                return new AdBannerStyledSpan(str, size, fontWeight, cBPhotoPassStyle.getStyle() != null ? zVarC : null, null);
            }
        }
        return null;
    }

    private static final int toTextAlign(String str) {
        if (Intrinsics.areEqual(str, "center")) {
            return j.b.a();
        }
        return Intrinsics.areEqual(str, "right") ? j.b.b() : j.b.f();
    }

    private static final AdBannerTextConfig toTextConfig(CBCustomizableText cBCustomizableText) {
        List listEmptyList;
        String text = cBCustomizableText.getText();
        if (text != null) {
            String str = text.length() > 0 ? text : null;
            if (str != null) {
                long jM429toComposeColor4WTKRHQ = StringExtensionsKt.m429toComposeColor4WTKRHQ(cBCustomizableText.getHex(), PhotoPassGalleryColors.INSTANCE.m471getPromoBannerDefaultText0d7_KjU());
                Float size = cBCustomizableText.getSize();
                float fFloatValue = size != null ? size.floatValue() : 16.0f;
                e0 fontWeight = toFontWeight(cBCustomizableText.getStyle());
                int fontStyle = toFontStyle(cBCustomizableText.getStyle());
                int textAlign = toTextAlign(cBCustomizableText.getAlignment());
                GalleryBannerPosition galleryBannerPositionFrom = GalleryBannerPosition.INSTANCE.from(cBCustomizableText.getPosition());
                boolean z = Intrinsics.areEqual(cBCustomizableText.getPosition(), "topLeft") || Intrinsics.areEqual(cBCustomizableText.getPosition(), "topRight");
                List styled = cBCustomizableText.getStyled();
                if (styled != null) {
                    listEmptyList = new ArrayList();
                    Iterator it = styled.iterator();
                    while (it.hasNext()) {
                        AdBannerStyledSpan styledSpan = toStyledSpan((CBPhotoPassStyle) it.next());
                        if (styledSpan != null) {
                            listEmptyList.add(styledSpan);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return new AdBannerTextConfig(str, jM429toComposeColor4WTKRHQ, fFloatValue, fontWeight, fontStyle, textAlign, galleryBannerPositionFrom, z, listEmptyList, null);
            }
        }
        return null;
    }
}
