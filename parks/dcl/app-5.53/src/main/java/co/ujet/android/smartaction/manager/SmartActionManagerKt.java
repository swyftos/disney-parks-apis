package co.ujet.android.smartaction.manager;

import co.ujet.android.smartaction.CobrowseSmartActionPushEvent;
import co.ujet.android.smartaction.InSessionSmartAction;
import co.ujet.android.smartaction.PhotoSmartActionPushEvent;
import co.ujet.android.smartaction.ScreenshotSmartActionPushEvent;
import co.ujet.android.smartaction.SmartActionPushEvent;
import co.ujet.android.smartaction.TextSmartActionPushEvent;
import co.ujet.android.smartaction.VerificationSmartActionPushEvent;
import co.ujet.android.smartaction.VideoSmartActionPushEvent;
import co.ujet.android.smartaction.insession.CobrowseSmartAction;
import co.ujet.android.smartaction.insession.PhotoSmartAction;
import co.ujet.android.smartaction.insession.ScreenshotSmartAction;
import co.ujet.android.smartaction.insession.TextSmartAction;
import co.ujet.android.smartaction.insession.VerificationSmartAction;
import co.ujet.android.smartaction.insession.VideoSmartAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
public final class SmartActionManagerKt {
    public static final InSessionSmartAction a(SmartActionPushEvent smartActionPushEvent) {
        if (smartActionPushEvent instanceof CobrowseSmartActionPushEvent) {
            return new CobrowseSmartAction(((CobrowseSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        if (smartActionPushEvent instanceof PhotoSmartActionPushEvent) {
            return new PhotoSmartAction(((PhotoSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        if (smartActionPushEvent instanceof ScreenshotSmartActionPushEvent) {
            return new ScreenshotSmartAction(((ScreenshotSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        if (smartActionPushEvent instanceof TextSmartActionPushEvent) {
            return new TextSmartAction(((TextSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        if (smartActionPushEvent instanceof VerificationSmartActionPushEvent) {
            return new VerificationSmartAction(((VerificationSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        if (smartActionPushEvent instanceof VideoSmartActionPushEvent) {
            return new VideoSmartAction(((VideoSmartActionPushEvent) smartActionPushEvent).communicationType);
        }
        throw new NoWhenBranchMatchedException();
    }
}
