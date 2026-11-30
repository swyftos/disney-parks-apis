package com.disney.wdpro.magicble.beacon.detector;

import android.content.Context;
import com.disney.wdpro.magicble.beacon.helper.MbleBeaconAdvertisingHelper;
import com.disney.wdpro.magicble.beacon.identifier.MbleCastBeaconIdentifier;
import com.disney.wdpro.magicble.beacon.identifier.MbleDetectedBeaconIdentifier;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleBeaconDetector_Factory implements e<MbleBeaconDetector> {
    private final j<MbleBeaconAdvertisingHelper> beaconAdvertisingHelperProvider;
    private final j<MbleCastBeaconIdentifier> castBeaconIdentifierProvider;
    private final j<Context> contextProvider;
    private final j<MbleDetectedBeaconIdentifier> detectedBeaconIdentifierProvider;

    private MbleBeaconDetector_Factory(j<Context> jVar, j<MbleBeaconAdvertisingHelper> jVar2, j<MbleDetectedBeaconIdentifier> jVar3, j<MbleCastBeaconIdentifier> jVar4) {
        this.contextProvider = jVar;
        this.beaconAdvertisingHelperProvider = jVar2;
        this.detectedBeaconIdentifierProvider = jVar3;
        this.castBeaconIdentifierProvider = jVar4;
    }

    public static MbleBeaconDetector_Factory create(j<Context> jVar, j<MbleBeaconAdvertisingHelper> jVar2, j<MbleDetectedBeaconIdentifier> jVar3, j<MbleCastBeaconIdentifier> jVar4) {
        return new MbleBeaconDetector_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MbleBeaconDetector newInstance(Context context, MbleBeaconAdvertisingHelper mbleBeaconAdvertisingHelper, MbleDetectedBeaconIdentifier mbleDetectedBeaconIdentifier, MbleCastBeaconIdentifier mbleCastBeaconIdentifier) {
        return new MbleBeaconDetector(context, mbleBeaconAdvertisingHelper, mbleDetectedBeaconIdentifier, mbleCastBeaconIdentifier);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleBeaconDetector m12get() {
        return newInstance((Context) this.contextProvider.get(), (MbleBeaconAdvertisingHelper) this.beaconAdvertisingHelperProvider.get(), (MbleDetectedBeaconIdentifier) this.detectedBeaconIdentifierProvider.get(), (MbleCastBeaconIdentifier) this.castBeaconIdentifierProvider.get());
    }
}
