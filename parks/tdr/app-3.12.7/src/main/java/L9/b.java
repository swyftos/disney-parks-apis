package L9;

import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: OnlineCheckInExplanationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\r\u0010\fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000e¨\u0006\u0014"}, d2 = {"LL9/b;", "", "", "titleResource", "messageResource", "noteFirstResource", "imageResource", "<init>", "(Ljava/lang/String;IIIII)V", "a", "I", "j", "()I", "b", "g", "c", "i", "d", "e", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum b {
    HOW_TO_SHARE(R$string.label_online_check_in_explanation_room_key_share_title, R$string.label_online_check_in_explanation_room_key_share_message, R$string.label_online_check_in_explanation_room_key_share_notes, R$drawable.img_online_check_in_how_to_share),
    HOW_TO_CHECK_IN(R$string.label_online_check_in_explanation_check_in_title, R$string.label_online_check_in_explanation_check_in_message, R$string.label_online_check_in_explanation_check_in_notes, R$drawable.img_online_check_in_how_to_check_in),
    HOW_TO_UNLOCK(R$string.label_online_check_in_explanation_unlock_title, R$string.label_online_check_in_explanation_unlock_message, 0, R$drawable.img_online_check_in_how_to_unlock, 4, null);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f7311i = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int titleResource;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int messageResource;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int noteFirstResource;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int imageResource;

    b(int i10, int i11, int i12, int i13) {
        this.titleResource = i10;
        this.messageResource = i11;
        this.noteFirstResource = i12;
        this.imageResource = i13;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getImageResource() {
        return this.imageResource;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMessageResource() {
        return this.messageResource;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getNoteFirstResource() {
        return this.noteFirstResource;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getTitleResource() {
        return this.titleResource;
    }

    /* synthetic */ b(int i10, int i11, int i12, int i13, int i14, C4440k c4440k) {
        this(i10, i11, (i14 & 4) != 0 ? 0 : i12, i13);
    }
}
