public final class Context {
    // class make as final because we don't want to extend this class
    // those objects must need to create in globally because may be use those in multiple methods
    private MachineOne machine1;
    private MachineTwo machine2;

    Context() {
        machine1 = new MachineOne();
        machine2 = new MachineTwo();
    }

    // we can arrange , define a set of operations involving multiple machines
    // All of the system operation arrange here then client don't need to arrange and excute because we are providing a simple interface to client
    public void executeMachines(){
        machine2.excuteTaskTwo();
        machine1.excuteTaskOne();
        machine2.excuteTaskOne();
        machine1.excuteTaskTwo();
    }
}
