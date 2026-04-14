package service;

import repository.ContactRepository;
import state.ContactState;
import vo.Contact;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ContactService {
    private final ContactState state;
    private final ContactRepository contactRepository;

    public ContactService(ContactState state, ContactRepository contactRepository) {
        this.state = state;
        this.contactRepository = contactRepository;
    }

    public Map<Long, Contact> findAll() {
        System.out.println("[ContactService.findAll()]");
        return contactRepository.findAll();
    }

    public boolean findById(Long id) {
        return contactRepository.findById(id);
    }

    public void update(Long updateId, String updatePhone) {
        System.out.println("[ContactService.update()]");
        //  해당 아이디 존재 확인
        boolean existId = contactRepository.findById(updateId);
        //  있다면 수정 요청
        if(existId){
            contactRepository.updateById(updateId, updatePhone);
            System.out.println("정상적으로 수정되었습니다.");
        }else{
            System.out.println("존재하지 않는 ID 입니다.");
        }
    }

    public void delete(Long deleteId) {
        System.out.println("[ContactService.delete()]");
        //  해당 아이디 존재 확인
        boolean existId = contactRepository.findById(deleteId);
        //  있다면 삭제 요청
        if(existId){
            System.out.println("정상적으로 삭제되었습니다.");
            contactRepository.deleteById(deleteId);
        }else{
            System.out.println("존재하지 않는 ID 입니다.");
        }
    }

    public Map<Long, Contact> search(String keyword) {
        System.out.println("[ContactService.search()]");
        //  결과를 담을 맵 선언
        Map<Long, Contact> result = new HashMap<>();
        //  전체를 돌면서 이름에 keyword가 있는지 확인
        //  있으면 result에다 담는다.
        for (Long key : state.getStore().keySet()) {
            Contact contact = state.getStore().get(key);
            if (contact.getName().contains(keyword)) {
                result.put(key, contact);
            }
        }
        return result;
    }

    public void insert(String name, int age, String phone) {
        System.out.println("[ContactService.insert()]");
        //Contact를 받은 데이터를 갖고 만들어요.
        Long id = state.getNextId();
        Contact contact = new Contact(id, name, age, phone);
        //  repository.ContactRepository.save()를 호출해서
        //  store에 저장
        contactRepository.save(id, contact);
    }
}
