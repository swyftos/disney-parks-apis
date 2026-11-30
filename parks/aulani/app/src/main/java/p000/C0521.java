package p000;

import com.assaabloy.seos.access.apdu.ApduCommand;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόόϕόό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0521 {

    /* JADX INFO: renamed from: щ04490449044904490449щ, reason: contains not printable characters */
    private final List<ApduCommand> f243704490449044904490449 = new ArrayList();

    /* JADX INFO: renamed from: ѬѬѬѬѬѬ046C, reason: contains not printable characters */
    public static C0521 m2008046C(List<String> list) {
        C0521 c0521 = new C0521();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            c0521.m2011046C046C046C046C(ApduCommand.parseHexString(it.next()));
        }
        return c0521;
    }

    /* JADX INFO: renamed from: Ѭ046C046C046C046C046CѬ, reason: contains not printable characters */
    public void m2009046C046C046C046C046C() {
        this.f243704490449044904490449.clear();
    }

    /* JADX INFO: renamed from: Ѭ046CѬѬѬѬ046C, reason: contains not printable characters */
    public List<ApduCommand> m2010046C046C() {
        return Collections.unmodifiableList(this.f243704490449044904490449);
    }

    /* JADX INFO: renamed from: ѬѬ046C046C046C046CѬ, reason: contains not printable characters */
    public void m2011046C046C046C046C(ApduCommand apduCommand) {
        this.f243704490449044904490449.add(apduCommand);
    }

    /* JADX INFO: renamed from: ѬѬ046CѬѬѬ046C, reason: contains not printable characters */
    public boolean m2012046C046C() {
        return this.f243704490449044904490449.isEmpty();
    }
}
