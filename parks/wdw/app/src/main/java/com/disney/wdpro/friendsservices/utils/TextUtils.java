package com.disney.wdpro.friendsservices.utils;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0007J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/friendsservices/utils/TextUtils;", "", "<init>", "()V", "isEmpty", "", "str", "", "equals", "a", "b", "split", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "expression", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUtils.kt\ncom/disney/wdpro/friendsservices/utils/TextUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,37:1\n37#2,2:38\n*S KotlinDebug\n*F\n+ 1 TextUtils.kt\ncom/disney/wdpro/friendsservices/utils/TextUtils\n*L\n36#1:38,2\n*E\n"})
public final class TextUtils {

    @NotNull
    public static final TextUtils INSTANCE = new TextUtils();

    private TextUtils() {
    }

    @JvmStatic
    public static final boolean equals(@Nullable CharSequence a, @Nullable CharSequence b) {
        if (a != null) {
            return a.equals(b);
        }
        return b == null;
    }

    @JvmStatic
    public static final boolean isEmpty(@Nullable CharSequence str) {
        return str == null || str.length() == 0;
    }

    @JvmStatic
    @NotNull
    public static final String[] split(@NotNull String text, @NotNull String expression) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(expression, "expression");
        return (String[]) StringsKt.split$default((CharSequence) text, new String[]{expression}, false, 0, 6, (Object) null).toArray(new String[0]);
    }
}
