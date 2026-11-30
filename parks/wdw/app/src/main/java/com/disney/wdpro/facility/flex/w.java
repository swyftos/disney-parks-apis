package com.disney.wdpro.facility.flex;

import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.views.AnimatedImageView;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/util/w;", "", "<init>", "()V", "", p.TYPE, "Lcom/disney/wdpro/support/dashboard/ImageType;", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageType;", "Lcom/disney/wdpro/support/views/AnimatedImageView$d;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/support/views/AnimatedImageView$d;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w {
    public static final int $stable = 0;

    @Inject
    public w() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1.equals("lottieName") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
    
        return com.disney.wdpro.support.views.AnimatedImageView.d.LOTTIE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        if (r1.equals("gifName") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        if (r1.equals("gifUrl") == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
    
        return com.disney.wdpro.support.views.AnimatedImageView.d.GIF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("lottieUrl") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatedImageView.d a(@Nullable String type) {
        if (type != null) {
            switch (type.hashCode()) {
                case -1246071029:
                    break;
                case 26279023:
                    break;
                case 467932874:
                    break;
                case 1539122512:
                    break;
            }
        }
        return AnimatedImageView.d.STATIC;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        if (r1.equals("lottieName") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        return com.disney.wdpro.support.dashboard.ImageType.ANIMATION;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003d, code lost:
    
        if (r1.equals("gifName") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        if (r1.equals("imageUrl") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004f, code lost:
    
        if (r1.equals("imageName") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        return com.disney.wdpro.support.dashboard.ImageType.STATIC;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
    
        if (r1.equals("gifUrl") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0060, code lost:
    
        return com.disney.wdpro.support.dashboard.ImageType.GIF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("lottieUrl") == false) goto L40;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImageType b(@Nullable String type) {
        if (type != null) {
            switch (type.hashCode()) {
                case -1246071029:
                    break;
                case -878349690:
                    break;
                case -859610604:
                    break;
                case 26279023:
                    break;
                case 58440220:
                    if (type.equals("peptasiaIcon")) {
                        return ImageType.PEPTASIA;
                    }
                    break;
                case 467932874:
                    break;
                case 1151378164:
                    if (type.equals("videoUrl")) {
                        return ImageType.VIDEO;
                    }
                    break;
                case 1539122512:
                    break;
            }
        }
        return ImageType.STATIC;
    }
}
