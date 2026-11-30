package com.disney.wdpro.facilityui.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007\"\"\u0010\f\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"", "", "a", "(Ljava/lang/String;)Z", "", "codePoint", "b", "(I)Z", "c", "", "Ljava/lang/Character$UnicodeBlock;", "kotlin.jvm.PlatformType", "JAPANASE_KANA_BLOCKS", "Ljava/util/List;", "KOREA_HANGUL_BLOCKS", "facility-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class z {

    @NotNull
    private static final List<Character.UnicodeBlock> JAPANASE_KANA_BLOCKS = CollectionsKt.listOf(new Character.UnicodeBlock[]{Character.UnicodeBlock.HIRAGANA, Character.UnicodeBlock.KATAKANA, Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS});

    @NotNull
    private static final List<Character.UnicodeBlock> KOREA_HANGUL_BLOCKS = CollectionsKt.listOf(new Character.UnicodeBlock[]{Character.UnicodeBlock.HANGUL_JAMO, Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO, Character.UnicodeBlock.HANGUL_SYLLABLES});

    public static final boolean a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = Character.codePointAt(str, iCharCount);
            if (Character.isIdeographic(iCodePointAt) || b(iCodePointAt) || c(iCodePointAt)) {
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    private static final boolean b(int i) {
        return JAPANASE_KANA_BLOCKS.contains(Character.UnicodeBlock.of(i));
    }

    private static final boolean c(int i) {
        return KOREA_HANGUL_BLOCKS.contains(Character.UnicodeBlock.of(i));
    }
}
