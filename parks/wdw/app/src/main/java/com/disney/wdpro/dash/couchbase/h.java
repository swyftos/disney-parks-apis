package com.disney.wdpro.dash.couchbase;

import android.content.Context;
import android.webkit.URLUtil;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\tJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u000bJ)\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0019\"\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/util/h;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "url", "f", "(Ljava/lang/String;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "urlString", "", "i", "(Ljava/lang/String;)Z", "g", "", "b", "(Ljava/lang/String;)V", "exceptUrl", "c", "h", "()Z", "e", "", "ext", "a", "(Ljava/lang/String;[Ljava/lang/String;)Z", "Landroid/content/Context;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyAnimationFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyAnimationFileUtils.kt\ncom/disney/wdpro/park/util/DisneyAnimationFileUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,144:1\n13805#2,2:145\n13805#2,2:147\n*S KotlinDebug\n*F\n+ 1 DisneyAnimationFileUtils.kt\ncom/disney/wdpro/park/util/DisneyAnimationFileUtils\n*L\n63#1:145,2\n110#1:147,2\n*E\n"})
public final class h {

    @NotNull
    private static final String DD_ANIMATIONS_FOLDER = "dd_animations";

    @NotNull
    public static final String JSON_EXTENSION = "json";

    @NotNull
    public static final String MP4_EXTENSION = "mp4";

    @NotNull
    private final Context context;
    public static final int $stable = 8;

    @Inject
    public h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final String d() {
        String str = this.context.getFilesDir().getAbsolutePath() + "/dd_animations/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    private final String f(String url) {
        String strGuessFileName = URLUtil.guessFileName(url, null, null);
        Intrinsics.checkNotNullExpressionValue(strGuessFileName, "guessFileName(...)");
        return strGuessFileName;
    }

    public final boolean a(@NotNull String url, @NotNull String... ext) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ext, "ext");
        String strSubstring = url.substring(StringsKt.lastIndexOf$default(url, ".", 0, false, 6, (Object) null) + 1, url.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        for (String str : ext) {
            if (StringsKt.endsWith(str, strSubstring, true)) {
                return true;
            }
        }
        return false;
    }

    public final void b(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        File file = new File(g(url));
        if (file.exists()) {
            file.delete();
        }
    }

    public final void c(@NotNull String exceptUrl) {
        Intrinsics.checkNotNullParameter(exceptUrl, "exceptUrl");
        File file = new File(d());
        String strF = f(exceptUrl);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (!Intrinsics.areEqual(file2.getName(), strF)) {
                    file2.delete();
                }
            }
        }
    }

    @Nullable
    public final String e() {
        try {
            String[] list = new File(d()).list();
            if (list != null && list.length != 0) {
                return d() + list[0];
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final String g(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return d() + f(url);
    }

    public final boolean h() {
        try {
            String strE = e();
            Intrinsics.checkNotNull(strE);
            return new File(strE).exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean i(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            return new File(g(urlString)).exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
