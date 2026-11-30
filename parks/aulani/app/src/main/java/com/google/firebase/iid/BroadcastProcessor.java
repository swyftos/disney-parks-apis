package com.google.firebase.iid;

import android.content.Intent;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@20.2.3 */
/* JADX INFO: loaded from: aulani-dex\classes6.dex */
interface BroadcastProcessor {
    Task<Integer> process(Intent intent);
}
