package p000kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import p000kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import p000kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class KotlinJvmBinaryPackageSourceElement implements SourceElement {

    @NotNull
    private final LazyJavaPackageFragment packageFragment;

    public KotlinJvmBinaryPackageSourceElement(@NotNull LazyJavaPackageFragment lazyJavaPackageFragment) {
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragment, "packageFragment");
        this.packageFragment = lazyJavaPackageFragment;
    }

    @Override // p000kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    @NotNull
    public SourceFile getContainingFile() {
        SourceFile sourceFile = SourceFile.NO_SOURCE_FILE;
        Intrinsics.checkNotNullExpressionValue(sourceFile, "NO_SOURCE_FILE");
        return sourceFile;
    }

    @NotNull
    public String toString() {
        return this.packageFragment + ComposeSessionReplayConstants.Formats.COLON_SPACE + this.packageFragment.getBinaryClasses$descriptors_jvm().keySet();
    }
}
