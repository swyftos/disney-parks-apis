package com.adobe.marketing.mobile.assurance.internal.ui.theme;

import androidx.compose.ui.text.font.FontFamily;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: AssuranceTheme.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts;", "", "()V", "font", "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts$Font;", "getFont$assurance_phoneRelease", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts$Font;", "Font", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Fonts {
    public static final Fonts INSTANCE = new Fonts();
    private static final Font font = new Font(new Dimensions.Size(12, 14, 16, 18, 20), FontFamily.INSTANCE.getSansSerif());

    /* JADX INFO: compiled from: AssuranceTheme.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Fonts$Font;", "", JingleFileTransferChild.ELEM_SIZE, "Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;", "family", "Landroidx/compose/ui/text/font/FontFamily;", "(Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;Landroidx/compose/ui/text/font/FontFamily;)V", "getFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "getSize", "()Lcom/adobe/marketing/mobile/assurance/internal/ui/theme/Dimensions$Size;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Font {
        private final FontFamily family;
        private final Dimensions.Size size;

        public Font(Dimensions.Size size, FontFamily family) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(family, "family");
            this.size = size;
            this.family = family;
        }

        public final Dimensions.Size getSize() {
            return this.size;
        }

        public final FontFamily getFamily() {
            return this.family;
        }
    }

    private Fonts() {
    }

    public final Font getFont$assurance_phoneRelease() {
        return font;
    }
}
