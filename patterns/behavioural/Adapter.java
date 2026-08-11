public class Adapter {

  void main() {
    BuisnessUnit buisnessUnit = new ExistingLogic();
    buisnessUnit.doesSomeCommonBehaviour();

    BuisnessUnit buisnessUnit2 = new NewThirdPartyStuffAdapter(new NewThirdPartyStuff());
    buisnessUnit2.doesSomeCommonBehaviour();
  }

}

interface BuisnessUnit {
  void doesSomeCommonBehaviour();
}

class ExistingLogic implements BuisnessUnit {

  @Override
  public void doesSomeCommonBehaviour() {
    System.out.println("ExistingLogic does this thing this way");
  }

}

class NewThirdPartyStuff {
  protected void sameKindOfBuisnessUnitBehaviour() {
    System.out.println("I do it may way or highway");
  }
}

class NewThirdPartyStuffAdapter implements BuisnessUnit {

  private NewThirdPartyStuff oldStuffObj;

  public NewThirdPartyStuffAdapter(NewThirdPartyStuff oldStuff) {
    this.oldStuffObj = oldStuff;

  }

  @Override
  public void doesSomeCommonBehaviour() {
    oldStuffObj.sameKindOfBuisnessUnitBehaviour();
  }

}
