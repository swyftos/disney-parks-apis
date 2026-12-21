package co.ujet.android.smartaction;

import co.ujet.android.data.constant.CommunicationType;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0006\u0002\u0003\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lco/ujet/android/smartaction/SmartActionPushEvent;", "", "Lco/ujet/android/smartaction/CobrowseSmartActionPushEvent;", "Lco/ujet/android/smartaction/PhotoSmartActionPushEvent;", "Lco/ujet/android/smartaction/ScreenshotSmartActionPushEvent;", "Lco/ujet/android/smartaction/TextSmartActionPushEvent;", "Lco/ujet/android/smartaction/VerificationSmartActionPushEvent;", "Lco/ujet/android/smartaction/VideoSmartActionPushEvent;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public interface SmartActionPushEvent {
    int a();

    String b();

    int c();

    CommunicationType d();
}
