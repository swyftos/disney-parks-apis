package com.disney.hkdlar.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.activities.HKDLARUnityActivity;
import com.unity3d.player.UnityPlayerActivity;
import kotlin.Metadata;
import rh.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/hkdlar/di/ArActivityBuilderModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/hkdlar/activities/HKDLARUnityActivity;", "contributesHKDLARUnityActivity", "()Lcom/disney/hkdlar/activities/HKDLARUnityActivity;", "Lrh/a;", "contributesOverrideUnityActivity", "()Lrh/a;", "Lcom/unity3d/player/UnityPlayerActivity;", "contributesUnityPlayerActivity", "()Lcom/unity3d/player/UnityPlayerActivity;", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ArActivityBuilderModule {
    public abstract HKDLARUnityActivity contributesHKDLARUnityActivity();

    public abstract a contributesOverrideUnityActivity();

    public abstract UnityPlayerActivity contributesUnityPlayerActivity();
}
