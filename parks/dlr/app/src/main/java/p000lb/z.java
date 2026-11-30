package p000lb;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import apptentive.com.android.feedback.Apptentive;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.g0;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.Options;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Llb/s;", "Lyb/p;", "options", "", "animated", "Landroid/graphics/ImageDecoder$Source;", "b", "(Llb/s;Lyb/p;Z)Landroid/graphics/ImageDecoder$Source;", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class z {
    @Nullable
    public static final ImageDecoder.Source b(@NotNull s sVar, @NotNull Options options, boolean z) {
        g0 g0VarS0;
        if (sVar.getFileSystem() == k.SYSTEM && (g0VarS0 = sVar.s0()) != null) {
            return ImageDecoder.createSource(g0VarS0.toFile());
        }
        s.a metadata = sVar.getMetadata();
        if (metadata instanceof a) {
            return ImageDecoder.createSource(options.getContext().getAssets(), ((a) metadata).getFilePath());
        }
        if (metadata instanceof e) {
            try {
                final AssetFileDescriptor assetFileDescriptor = ((e) metadata).getAssetFileDescriptor();
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: lb.y
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return z.c(assetFileDescriptor);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (metadata instanceof u) {
            u uVar = (u) metadata;
            if (Intrinsics.areEqual(uVar.getPackageName(), options.getContext().getPackageName())) {
                return ImageDecoder.createSource(options.getContext().getResources(), uVar.getResId());
            }
        }
        if (!(metadata instanceof d)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z || ((d) metadata).getByteBuffer().isDirect()) {
            return ImageDecoder.createSource(((d) metadata).getByteBuffer());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssetFileDescriptor c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}
