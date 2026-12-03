package p032kotlin.reflect.jvm.internal.impl.incremental;

import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import p032kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import p032kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import p032kotlin.reflect.jvm.internal.impl.name.Name;
import p032kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class UtilsKt {
    public static final void record(LookupTracker lookupTracker, LookupLocation from, ClassDescriptor scopeOwner, Name name) {
        LocationInfo location;
        C1346t.f(lookupTracker, "<this>");
        C1346t.f(from, "from");
        C1346t.f(scopeOwner, "scopeOwner");
        C1346t.f(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.INSTANCE || (location = from.getLocation()) == null) {
            return;
        }
        Position position = lookupTracker.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION();
        String filePath = location.getFilePath();
        String strAsString = DescriptorUtils.getFqName(scopeOwner).asString();
        ScopeKind scopeKind = ScopeKind.CLASSIFIER;
        String strAsString2 = name.asString();
        C1346t.e(strAsString2, "asString(...)");
        lookupTracker.record(filePath, position, strAsString, scopeKind, strAsString2);
    }

    public static final void recordPackageLookup(LookupTracker lookupTracker, LookupLocation from, String packageFqName, String name) {
        LocationInfo location;
        C1346t.f(lookupTracker, "<this>");
        C1346t.f(from, "from");
        C1346t.f(packageFqName, "packageFqName");
        C1346t.f(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.INSTANCE || (location = from.getLocation()) == null) {
            return;
        }
        lookupTracker.record(location.getFilePath(), lookupTracker.getRequiresPosition() ? location.getPosition() : Position.Companion.getNO_POSITION(), packageFqName, ScopeKind.PACKAGE, name);
    }

    public static final void record(LookupTracker lookupTracker, LookupLocation from, PackageFragmentDescriptor scopeOwner, Name name) {
        C1346t.f(lookupTracker, "<this>");
        C1346t.f(from, "from");
        C1346t.f(scopeOwner, "scopeOwner");
        C1346t.f(name, "name");
        String strAsString = scopeOwner.getFqName().asString();
        String strAsString2 = name.asString();
        C1346t.e(strAsString2, "asString(...)");
        recordPackageLookup(lookupTracker, from, strAsString, strAsString2);
    }
}
