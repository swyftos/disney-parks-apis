package androidx.test.uiautomator;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
interface Searchable {
    UiObject2 findObject(BySelector bySelector);

    List findObjects(BySelector bySelector);

    boolean hasObject(BySelector bySelector);
}
