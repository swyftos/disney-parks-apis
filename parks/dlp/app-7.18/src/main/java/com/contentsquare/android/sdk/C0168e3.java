package com.contentsquare.android.sdk;

import androidx.annotation.WorkerThread;
import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nMutationDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
public final class C0168e3 {

    @Nullable
    public ViewLight a;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.e3$a */
    @SourceDebugExtension({"SMAP\nMutationDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n2624#2,3:144\n*S KotlinDebug\n*F\n+ 1 MutationDetector.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/MutationDetector$Companion\n*L\n132#1:144,3\n*E\n"})
    public static final class a {
        public static void a(ViewLight viewLight, ViewLight viewLight2, long j, ArrayList arrayList) {
            if (viewLight.getRecordingId() != viewLight2.getRecordingId()) {
                arrayList.add(new C0188g3(j, viewLight.getRecordingId()));
                arrayList.add(new C0178f3(j, viewLight2.getParentId(), viewLight2.getIndexInParent(), viewLight2));
                return;
            }
            if (ViewLight.INSTANCE.hasChangedSinceThePreviousFrame(viewLight, viewLight2)) {
                arrayList.add(new C0198h3(j, viewLight2.getRecordingId(), viewLight2));
            }
            List<ViewLight> children = viewLight2.getChildren();
            List<ViewLight> children2 = viewLight.getChildren();
            for (ViewLight viewLight3 : children) {
                if (children2 == null || !children2.isEmpty()) {
                    Iterator<T> it = children2.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (((ViewLight) it.next()).getRecordingId() != viewLight3.getRecordingId());
                }
                arrayList.add(new C0178f3(j, viewLight3.getParentId(), viewLight3.getIndexInParent(), viewLight3));
            }
            for (ViewLight viewLight4 : children2) {
                Iterator<ViewLight> it2 = children.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList.add(new C0188g3(j, viewLight4.getRecordingId()));
                        break;
                    }
                    ViewLight next = it2.next();
                    if (viewLight4.getRecordingId() == next.getRecordingId()) {
                        a(viewLight4, next, j, arrayList);
                        break;
                    }
                }
            }
        }
    }

    @WorkerThread
    @NotNull
    public final synchronized ArrayList a(@NotNull ViewLight viewLight, long j) {
        ArrayList arrayList;
        try {
            Intrinsics.checkNotNullParameter(viewLight, "currentTreeLight");
            ViewLight viewLight2 = this.a;
            arrayList = new ArrayList();
            if (viewLight2 == null) {
                arrayList.add(new C0178f3(j, -1L, -1, viewLight));
            } else {
                a.a(viewLight2, viewLight, j, arrayList);
            }
            ViewLight viewLight3 = this.a;
            this.a = viewLight;
            if (viewLight3 != null) {
                ViewLight.INSTANCE.recycleRecursive(viewLight3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }
}
