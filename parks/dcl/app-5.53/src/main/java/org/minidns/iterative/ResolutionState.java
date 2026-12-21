package org.minidns.iterative;

import java.net.InetAddress;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.minidns.MiniDnsException;
import org.minidns.dnsmessage.DnsMessage;
import org.minidns.dnsmessage.Question;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ResolutionState {
    private final HashMap<InetAddress, Set<Question>> map = new HashMap<>();
    private final IterativeDnsClient recursiveDnsClient;
    private int steps;

    ResolutionState(IterativeDnsClient iterativeDnsClient) {
        this.recursiveDnsClient = iterativeDnsClient;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.minidns.MiniDnsException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [org.minidns.iterative.IterativeClientException$LoopDetected, org.minidns.iterative.IterativeClientException$MaxIterativeStepsReached] */
    void recurse(InetAddress inetAddress, DnsMessage dnsMessage) throws MiniDnsException {
        Question question = dnsMessage.getQuestion();
        if (!this.map.containsKey(inetAddress)) {
            this.map.put(inetAddress, new HashSet());
        } else if (this.map.get(inetAddress).contains(question)) {
            throw new IterativeClientException.LoopDetected(inetAddress, question);
        }
        int i = this.steps + 1;
        this.steps = i;
        if (i > this.recursiveDnsClient.maxSteps) {
            throw new IterativeClientException.MaxIterativeStepsReached();
        }
        this.map.get(inetAddress).add(question);
    }

    void decrementSteps() {
        this.steps--;
    }
}
