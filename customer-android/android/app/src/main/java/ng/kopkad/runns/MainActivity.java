package ng.kopkad.runns;

import com.getcapacitor.BridgeActivity;

/**
 * Runns: the customer web app (runns.kopkad.ng/order) in an Android shell. No native code of its
 * own: the web view asks for the camera (list photos, package photos), the microphone (voice
 * notes) and location (delivery spot) when a page needs them, and Paystack opens inside the page.
 */
public class MainActivity extends BridgeActivity {}
