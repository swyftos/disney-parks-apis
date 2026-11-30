package co.ujet.android.commons.domain.chat.message;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickReplyButton.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lco/ujet/android/commons/domain/chat/message/QuickReplyLinkButton;", "Lco/ujet/android/commons/domain/chat/message/QuickReplyButton;", "title", "", AnalyticsConstants.LINK, "eventParams", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class QuickReplyLinkButton extends QuickReplyButton {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickReplyLinkButton(String title, String link, HashMap<String, Object> map) {
        super(title, link, map, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(link, "link");
    }
}
