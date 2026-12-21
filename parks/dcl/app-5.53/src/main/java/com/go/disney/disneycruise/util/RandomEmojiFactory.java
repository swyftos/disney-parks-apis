package com.go.disney.disneycruise.util;

import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: RandomEmojiFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/util/RandomEmojiFactory;", "", "<init>", "()V", "EMOJIS", "", "generateRandomEmoji", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RandomEmojiFactory {
    public static final RandomEmojiFactory INSTANCE = new RandomEmojiFactory();
    private static final int[] EMOJIS = {R$drawable.countdownemoji_01, R$drawable.countdownemoji_02, R$drawable.countdownemoji_03, R$drawable.countdownemoji_04, R$drawable.countdownemoji_05, R$drawable.countdownemoji_06, R$drawable.countdownemoji_07, R$drawable.countdownemoji_08, R$drawable.countdownemoji_09, R$drawable.countdownemoji_10, R$drawable.countdownemoji_11, R$drawable.countdownemoji_12, R$drawable.countdownemoji_13, R$drawable.countdownemoji_14, R$drawable.countdownemoji_15, R$drawable.countdownemoji_16, R$drawable.countdownemoji_17, R$drawable.countdownemoji_18, R$drawable.countdownemoji_19, R$drawable.countdownemoji_20, R$drawable.countdownemoji_21, R$drawable.countdownemoji_22, R$drawable.countdownemoji_23, R$drawable.countdownemoji_24, R$drawable.countdownemoji_25, R$drawable.countdownemoji_26, R$drawable.countdownemoji_27, R$drawable.countdownemoji_28, R$drawable.countdownemoji_29, R$drawable.countdownemoji_30, R$drawable.countdownemoji_31, R$drawable.countdownemoji_32, R$drawable.countdownemoji_33, R$drawable.countdownemoji_34, R$drawable.countdownemoji_35, R$drawable.countdownemoji_36, R$drawable.countdownemoji_37, R$drawable.countdownemoji_38, R$drawable.countdownemoji_39, R$drawable.countdownemoji_40};
    public static final int $stable = 8;

    private RandomEmojiFactory() {
    }

    @JvmStatic
    public static final int generateRandomEmoji() {
        int[] iArr = EMOJIS;
        return iArr[new Random().nextInt(iArr.length)];
    }
}
