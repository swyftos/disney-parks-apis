'use strict';
Java.perform(function () {
  var CERT_B64 = "MIIDfTCCAmWgAwIBAgIEXqO1pjANBgkqhkiG9w0BAQsFADBuMQswCQYDVQQGEwJ1czELMAkGA1UECBMCY2ExEDAOBgNVBAcTB2J1cmJhbmsxDTALBgNVBAoTBHR3ZGMxFjAUBgNVBAsTDWRpc25leWFuZHJvaWQxGTAXBgNVBAMTEHdkcHJvYW5kcm9pZDIwMTUwIBcNMTUwNzI4MTczMDAxWhgPMjA3MDA0MzAxNzMwMDFaMG4xCzAJBgNVBAYTAnVzMQswCQYDVQQIEwJjYTEQMA4GA1UEBxMHYnVyYmFuazENMAsGA1UEChMEdHdkYzEWMBQGA1UECxMNZGlzbmV5YW5kcm9pZDEZMBcGA1UEAxMQd2Rwcm9hbmRyb2lkMjAxNTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAMZua+Bt6GL5t31BfS19omrgiMNDJjIwfwxQa11JOWtwPBRygPpuL5n7SsNm++T9fP39QG5xnmJKeeVRakBMIqjhd9TFm74xBb4m6/T7VUwayUum68NB4NftL0NW5ExIEUiwhFgGskE1MNbFdUhM63ZRdlxBDsV62go+Q3kcR/BSQf9VuJAlwQhg8sKC4zg9/bSWh2/hKQT43nSn4w5J/WPGyCbueO82XYTL7OFwdP2EqE1MWGoQOZKyYecMd/uh0nbl/3Um49o/PRIOMUs9b1ERdUGnzhSvkgPATZVCBVaP7qr+CqeERDmdMJUX1aLt5yGKAV+oj8MP7mxeEfee6ccCAwEAAaMhMB8wHQYDVR0OBBYEFHAL9qqDaGAMId2lUjOOBHftyJ/vMA0GCSqGSIb3DQEBCwUAA4IBAQCCc3He/U1kdWI7DckZzF+qbt/wbHqdmxj+y0f0R7xPd7PKxjOV4BUT3SzP0HXHDc43B4MYYS4xFaKZN2vhn3uarX2xOs18tL2blKdVCelpnN13jF1tpfKPB7VRQMUnxX/Ml6GDM03kwmGm25HE8GgvrfH0RXNYbYDGgTcLZrLWC5MBlRF2r9yUAKHshxglBWuK1ME5RAj4VFj3mV3K1JIdhgUHs8ABYwBnT7faLgAuiSfdQ9/19p9k38l/CuWdNFbLJQpxk/Eqb4WAMTQyI5c+Ik/4lCyCk1918A7sYLFFkVl13HqqrDZJNjz9YTqLT65xtDN+ibsOpz8wamdA+PWw";

  function findUse(name) {
    var res = null;
    Java.enumerateClassLoaders({
      onMatch: function (l) { if (res) return; try { l.loadClass(name); res = Java.ClassFactory.get(l).use(name); } catch (e) {} },
      onComplete: function () {}
    });
    return res;
  }

  // 1) signing-cert spoof
  try {
    var der = Java.use('android.util.Base64').decode(CERT_B64, 0);
    var Signature = Java.use('android.content.pm.Signature');
    var fakeSigs = Java.array('android.content.pm.Signature', [Signature.$new(der)]);
    var PM = Java.use('android.app.ApplicationPackageManager');
    var SELF = 'com.disney.wdw.android';
    PM.getPackageInfo.overload('java.lang.String', 'int').implementation = function (p, f) {
      var info = this.getPackageInfo(p, f);
      if (p === SELF) {
        try { if (info.signatures.value !== null) info.signatures.value = fakeSigs; } catch (e) {}
      }
      return info;
    };
    send({ t: 'info', msg: 'sig spoof installed (scoped to ' + SELF + ')' });
  } catch (e) { send({ t: 'info', msg: 'sig spoof err: ' + e }); }

  // 2) ASSA ABLOY MobileKeys: swallow integrity (code 25) in every loader
  var mk = 0;
  Java.enumerateClassLoaders({
    onMatch: function (loader) {
      try {
        loader.loadClass('com.assaabloy.mobilekeys.api.MobileKeysApi');
        var MK = Java.ClassFactory.get(loader).use('com.assaabloy.mobilekeys.api.MobileKeysApi');
        MK.initialize.overload('android.content.Context', 'com.assaabloy.mobilekeys.api.ApiConfiguration', 'com.assaabloy.mobilekeys.api.ble.ScanConfiguration').implementation = function (c, a, s) {
          try { this.initialize(c, a, s); } catch (e) { send({ t: 'info', msg: 'MK.initialize swallowed' }); }
        };
        mk++;
      } catch (e) {}
    },
    onComplete: function () { send({ t: 'info', msg: 'MK loaders hooked: ' + mk }); }
  });

  // 3) okhttp traffic logger — deferred until okhttp classes load (network use)
  var okOn = false;
  var timer = setInterval(function () {
    if (okOn) { clearInterval(timer); return; }
    Java.perform(function () {
      var Bridge = findUse('okhttp3.internal.http.BridgeInterceptor');
      if (!Bridge) return;
      var Buffer = findUse('okio.Buffer');
      function clip(x){ return (x && x.length>20000)? x.substring(0,20000)+'…<trunc '+x.length+'>' : x; }
      function rbody(rq){ try{ var b=rq.body(); if(b===null)return null; var k=Buffer.$new(); b.writeTo(k); var s=k.readUtf8(); k.close(); return clip(s);}catch(e){return '<req '+e+'>';} }
      Bridge.intercept.implementation = function (chain) {
        var m='?',u='<err>',rh='',rb=null;
        try { var rq=chain.request(); m=rq.method(); u=rq.url().toString(); rh=rq.headers().toString(); rb=rbody(rq);}catch(e){u='<rq '+e+'>';}
        var resp=this.intercept(chain);
        var code=-1,sh='',sb=null;
        try { code=resp.code(); sh=resp.headers().toString(); sb=clip(resp.peekBody(65536).string()); }catch(e){ sb='<rs '+e+'>'; }
        send({ t:'http', ts:Date.now(), method:m, url:u, reqHeaders:rh, reqBody:rb, code:code, respHeaders:sh, respBody:sb });
        return resp;
      };
      okOn = true;
      send({ t: 'info', msg: 'okhttp logger installed' });
    });
  }, 500);

  // 4) okhttp WebSocket frames (blipsync sync data channel: pub/semipriv/priv)
  try {
    var RWS = findUse('okhttp3.internal.ws.RealWebSocket');
    if (RWS) {
      function clipw(x){ return (x && x.length>4000)? x.substring(0,4000)+'…<'+x.length+'>' : x; }
      try { RWS.send.overload('java.lang.String').implementation = function(s){ try{ send({t:'ws',dir:'out',kind:'text',size:(''+s).length,data:clipw(''+s)});}catch(e){} return this.send(s); }; } catch(e){}
      try { RWS.send.overload('okio.ByteString').implementation = function(b){ try{ send({t:'ws',dir:'out',kind:'bin',size:b.size(),b64:b.base64().substring(0,512)});}catch(e){} return this.send(b); }; } catch(e){}
      try { RWS.onReadMessage.overload('java.lang.String').implementation = function(s){ try{ send({t:'ws',dir:'in',kind:'text',size:(''+s).length,data:clipw(''+s)});}catch(e){} return this.onReadMessage(s); }; } catch(e){}
      try { RWS.onReadMessage.overload('okio.ByteString').implementation = function(b){ try{ send({t:'ws',dir:'in',kind:'bin',size:b.size(),b64:b.base64().substring(0,512)});}catch(e){} return this.onReadMessage(b); }; } catch(e){}
      send({ t: 'info', msg: 'ws hook installed' });
    } else { send({ t: 'info', msg: 'ws hook: RealWebSocket not found' }); }
  } catch (e) { send({ t: 'info', msg: 'ws hook err: ' + e }); }

  send({ t: 'info', msg: 'init done; okhttp logger pending first network use' });
});
