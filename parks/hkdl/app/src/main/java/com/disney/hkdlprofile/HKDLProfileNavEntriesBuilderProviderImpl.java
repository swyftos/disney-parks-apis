package com.disney.hkdlprofile;

import android.content.Context;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.wdpro.aligator.NavigationEntry;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \f2\u00020\u0001:\u0001\fB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProviderImpl;", "Lcom/disney/hkdlprofile/HKDLProfileNavEntriesBuilderProvider;", "<init>", "()V", "getHKDLProfileWebServicesNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "activity", "Landroid/content/Context;", "entryPt", "", "lightBoxNavigationEntry", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class HKDLProfileNavEntriesBuilderProviderImpl implements HKDLProfileNavEntriesBuilderProvider {

    @JvmField
    public static final p70.d ANIMATIONS = new p70.d();

    @Inject
    public HKDLProfileNavEntriesBuilderProviderImpl() {
    }

    @Override // com.disney.hkdlprofile.HKDLProfileNavEntriesBuilderProvider
    public NavigationEntry<?> getHKDLProfileWebServicesNavigationEntry(Context activity, String entryPt, LightBoxNavigationEntry lightBoxNavigationEntry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPt, "entryPt");
        Intrinsics.checkNotNullParameter(lightBoxNavigationEntry, "lightBoxNavigationEntry");
        return HKDLProfileWebServices.INSTANCE.createNavigationEntry(activity, entryPt, lightBoxNavigationEntry);
    }
}
